package com.autobots.automanager.seguranca;

import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private ServicoUsuario servicoUsuario;

    @Autowired
    private ProvedorJwt provedorJwt;

    @PostMapping("/login")
    public ResponseEntity<RespostaToken> login(@RequestBody RequisicaoLogin req) {
        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getNomeUsuario(), req.getSenha()));
        UserDetails ud = servicoUsuario.loadUserByUsername(req.getNomeUsuario());
        String token = provedorJwt.gerarToken(ud);
        return ResponseEntity.ok(new RespostaToken(token));
    }

    @Data
    public static class RequisicaoLogin {
        private String nomeUsuario;
        private String senha;
    }

    @Data
    public static class RespostaToken {
        private final String token;
    }
}
