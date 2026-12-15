package com.fintrack.shared.config;

/*
 * FT-102 | Botão Authorize do Swagger.
 *
 * O que fazer:
 * 1. Coloque @Configuration e @OpenAPIDefinition(info = @Info(title = "FinTrack API", version = "v1"), security
 *    = @SecurityRequirement(name = "bearerAuth")).
 * 2. Coloque @SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer",
 *    bearerFormat = "JWT").
 *
 * Dica: o Swagger já funciona sem esta classe em /swagger-ui.html; ela só adiciona o campo para colar o token.
 */
public class OpenApiConfig {
}
