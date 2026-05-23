package com.autobots.automanager.seguranca;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ProvedorJwt {

    @Value("${jwt.secret}")
    private String segredo;

    @Value("${jwt.expiration}")
    private long expiracao;

    private SecretKey chave() {
        return Keys.hmacShaKeyFor(segredo.getBytes(StandardCharsets.UTF_8));
    }

    public String gerarToken(UserDetails usuario) {
        List<String> perfis = usuario.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
        return Jwts.builder()
                .subject(usuario.getUsername())
                .claim("perfis", perfis)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + expiracao))
                .signWith(chave())
                .compact();
    }

    public String extrairNomeUsuario(String token) {
        return claims(token).getSubject();
    }

    public boolean tokenValido(String token, UserDetails usuario) {
        try {
            String nome = extrairNomeUsuario(token);
            Date exp = claims(token).getExpiration();
            return nome.equals(usuario.getUsername()) && exp.after(new Date());
        } catch (Exception e) {
            return false;
        }
    }

    private Claims claims(String token) {
        return Jwts.parser().verifyWith(chave()).build()
                .parseSignedClaims(token).getPayload();
    }
}
