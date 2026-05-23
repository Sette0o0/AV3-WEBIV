package com.autobots.automanager.controladores;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.web.bind.annotation.*;

import com.autobots.automanager.entitades.CredencialUsuarioSenha;
import com.autobots.automanager.entitades.Venda;
import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.representacoes.TransacaoRecurso;
import com.autobots.automanager.repositorios.PessoaRepositorio;
import com.autobots.automanager.repositorios.TransacaoRepositorio;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {

    @Autowired
    private TransacaoRepositorio repositorio;

    @Autowired
    private PessoaRepositorio pessoaRepositorio;

    private Usuario resolverUsuarioAutenticado(Authentication auth) {
        String nomeUsuario = auth.getName();
        return pessoaRepositorio.findAll().stream()
                .filter(u -> u.getCredenciais().stream()
                        .anyMatch(c -> c instanceof CredencialUsuarioSenha cus
                                && cus.getNomeUsuario().equals(nomeUsuario)))
                .findFirst().orElse(null);
    }

    private boolean isCliente(Authentication auth) {
        return auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_CLIENTE"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TransacaoRecurso> buscarTransacao(@PathVariable Long id, Authentication auth) {
        return (ResponseEntity<TransacaoRecurso>) repositorio.findById(id)
                .map(venda -> {
                    if (isCliente(auth)) {
                        Usuario eu = resolverUsuarioAutenticado(auth);
                        if (eu == null || !venda.getCliente().getId().equals(eu.getId())) {
                            return ResponseEntity.<TransacaoRecurso>status(HttpStatus.FORBIDDEN).build();
                        }
                    }
                    TransacaoRecurso recurso = new TransacaoRecurso(venda);
                    recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).buscarTransacao(id, auth)).withSelfRel());
                    recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).listarTransacoes(auth)).withRel("transacoes"));
                    return ResponseEntity.ok(recurso);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<CollectionModel<TransacaoRecurso>> listarTransacoes(Authentication auth) {
        List<Venda> vendas;

        if (isCliente(auth)) {
            Usuario eu = resolverUsuarioAutenticado(auth);
            if (eu == null) return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            vendas = repositorio.findByCliente(eu);
        } else {
            vendas = repositorio.findAll();
        }

        List<TransacaoRecurso> recursos = vendas.stream()
                .map(venda -> {
                    TransacaoRecurso recurso = new TransacaoRecurso(venda);
                    recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).buscarTransacao(venda.getId(), auth)).withSelfRel());
                    return recurso;
                })
                .collect(Collectors.toList());

        CollectionModel<TransacaoRecurso> colecao = CollectionModel.of(recursos,
                WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).listarTransacoes(auth)).withSelfRel());
        return ResponseEntity.ok(colecao);
    }

    @PostMapping
    public ResponseEntity<TransacaoRecurso> registrarTransacao(@RequestBody Venda venda, Authentication auth) {
        if (auth.getAuthorities().contains(new SimpleGrantedAuthority("ROLE_VENDEDOR"))) {
            Usuario eu = resolverUsuarioAutenticado(auth);
            if (eu != null) venda.setFuncionario(eu);
        }
        venda.setCadastro(new Date());
        Venda salva = repositorio.save(venda);
        TransacaoRecurso recurso = new TransacaoRecurso(salva);
        recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).buscarTransacao(salva.getId(), auth)).withSelfRel());
        recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).listarTransacoes(auth)).withRel("transacoes"));
        return ResponseEntity.status(HttpStatus.CREATED).body(recurso);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransacaoRecurso> atualizarTransacao(@PathVariable Long id, @RequestBody Venda dados, Authentication auth) {
        return repositorio.findById(id)
                .map(venda -> {
                    if (dados.getIdentificacao() != null) venda.setIdentificacao(dados.getIdentificacao());
                    if (dados.getCliente() != null) venda.setCliente(dados.getCliente());
                    if (dados.getFuncionario() != null) venda.setFuncionario(dados.getFuncionario());
                    if (dados.getVeiculo() != null) venda.setVeiculo(dados.getVeiculo());
                    if (dados.getMercadorias() != null && !dados.getMercadorias().isEmpty()) venda.getMercadorias().addAll(dados.getMercadorias());
                    if (dados.getServicos() != null && !dados.getServicos().isEmpty()) venda.getServicos().addAll(dados.getServicos());
                    Venda atualizada = repositorio.save(venda);
                    TransacaoRecurso recurso = new TransacaoRecurso(atualizada);
                    recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).buscarTransacao(id, auth)).withSelfRel());
                    recurso.add(WebMvcLinkBuilder.linkTo(WebMvcLinkBuilder.methodOn(TransacaoController.class).listarTransacoes(auth)).withRel("transacoes"));
                    return ResponseEntity.ok(recurso);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTransacao(@PathVariable Long id) {
        if (!repositorio.existsById(id)) return ResponseEntity.notFound().build();
        repositorio.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
