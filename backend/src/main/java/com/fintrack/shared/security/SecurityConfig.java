package com.fintrack.shared.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

/*
 * FT-101 e FT-102 | Configuração de segurança.
 *
 * O código abaixo é TEMPORÁRIO: libera todas as rotas para o projeto rodar até o FT-102 terminar.
 * Sem ele, o Spring Security bloquearia tudo, inclusive o /hello.
 *
 * O que fazer:
 * 1. FT-101: crie o @Bean PasswordEncoder, devolvendo new BCryptPasswordEncoder().
 * 2. FT-102: troque o corpo do securityFilterChain: csrf desligado, sessão STATELESS, rotas públicas
 *    (/hello, /auth/**, /swagger-ui/**, /swagger-ui.html, /v3/api-docs/**, /error), o resto
 *    authenticated(), e oauth2ResourceServer com jwt.
 * 3. FT-102: @Bean JwtEncoder (NimbusJwtEncoder) e @Bean JwtDecoder (NimbusJwtDecoder.withSecretKey) com
 *    chave HS256 feita de fintrack.jwt.secret (application.yml). Exija pelo menos 32 bytes.
 * 4. FT-102: @Bean CorsConfigurationSource liberando só fintrack.cors.allowed-origin.
 * 5. FT-602: perfis CHILD não podem acessar /children/**.
 *
 * Dica: documentação de referência: Spring Security, seção OAuth 2.0 Resource Server JWT.
 */
@Configuration
public class SecurityConfig {

    // TEMPORÁRIO até o FT-102: todas as rotas abertas.
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth.anyRequest().permitAll());
        return http.build();
    }
}
