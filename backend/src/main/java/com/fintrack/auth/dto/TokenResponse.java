package com.fintrack.auth.dto;

/*
 * FT-102 | Resposta do login.
 *
 * O que fazer:
 * 1. Componentes: String accessToken, String tokenType (sempre "Bearer"), long expiresIn (em segundos).
 *
 * Dica: o front envia o token em toda requisição no header Authorization: Bearer <token>.
 */
public record TokenResponse() {
}
