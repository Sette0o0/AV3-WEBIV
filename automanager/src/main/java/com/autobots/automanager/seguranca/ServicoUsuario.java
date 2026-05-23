package com.autobots.automanager.seguranca;

import com.autobots.automanager.entitades.Credencial;
import com.autobots.automanager.entitades.CredencialUsuarioSenha;
import com.autobots.automanager.entitades.Usuario;
import com.autobots.automanager.repositorios.PessoaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ServicoUsuario implements UserDetailsService {

    @Autowired
    private PessoaRepositorio repositorio;

    @Override
    public UserDetails loadUserByUsername(String nomeUsuario) throws UsernameNotFoundException {
        Usuario usuario = repositorio.findAll().stream()
                .filter(u -> u.getCredenciais().stream()
                        .anyMatch(c -> c instanceof CredencialUsuarioSenha cus
                                && cus.getNomeUsuario().equals(nomeUsuario)))
                .findFirst()
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + nomeUsuario));

        CredencialUsuarioSenha cred = (CredencialUsuarioSenha) usuario.getCredenciais().stream()
                .filter(c -> c instanceof CredencialUsuarioSenha cus && cus.getNomeUsuario().equals(nomeUsuario))
                .findFirst().orElseThrow();

        List<SimpleGrantedAuthority> authorities = usuario.getPerfis().stream()
                .map(p -> new SimpleGrantedAuthority(p.name()))
                .collect(Collectors.toList());

        return new User(cred.getNomeUsuario(), cred.getSenha(), authorities);
    }
}
