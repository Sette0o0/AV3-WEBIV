package com.autobots.automanager.seguranca;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class ConfiguracaoSeguranca {

    @Autowired
    private FiltroJwt filtroJwt;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth

                .requestMatchers("/auth/login").permitAll()
                .requestMatchers("/h2-console/**").permitAll()

                .requestMatchers("/empresa/**").hasRole("ADMINISTRADOR")

                .requestMatchers(HttpMethod.DELETE, "/pessoa/**").hasRole("ADMINISTRADOR")
                .requestMatchers(HttpMethod.POST, "/pessoa").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")
                .requestMatchers(HttpMethod.PUT, "/pessoa/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")
                .requestMatchers(HttpMethod.GET, "/pessoa/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")
                .requestMatchers(HttpMethod.GET, "/pessoa").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")

                .requestMatchers(HttpMethod.POST, "/produto").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.PUT, "/produto/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.DELETE, "/produto/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.GET, "/produto/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/produto").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")

                .requestMatchers(HttpMethod.POST, "/atividade").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.PUT, "/atividade/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.DELETE, "/atividade/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.GET, "/atividade/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/atividade").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")

                .requestMatchers(HttpMethod.DELETE, "/transacao/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.PUT, "/transacao/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.POST, "/transacao").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")
                .requestMatchers(HttpMethod.GET, "/transacao/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/transacao").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")

                .requestMatchers(HttpMethod.GET, "/automovel/**").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/automovel").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR", "CLIENTE")
                .requestMatchers(HttpMethod.POST, "/automovel").hasAnyRole("ADMINISTRADOR", "GERENTE", "VENDEDOR")
                .requestMatchers(HttpMethod.PUT, "/automovel/**").hasAnyRole("ADMINISTRADOR", "GERENTE")
                .requestMatchers(HttpMethod.DELETE, "/automovel/**").hasAnyRole("ADMINISTRADOR", "GERENTE")

                .anyRequest().authenticated()
            )
            .headers(h -> h.frameOptions(f -> f.disable()))
            .addFilterBefore(filtroJwt, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}
