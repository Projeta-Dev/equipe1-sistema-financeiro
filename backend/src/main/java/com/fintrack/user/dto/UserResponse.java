package com.fintrack.user.dto;

/*
 * FT-101 | Dados públicos do usuário.
 *
 * O que fazer:
 * 1. Componentes: Long id, String name, String email, Role role.
 * 2. Crie o método estático from(User x) que converte a entidade. Nunca devolva a entidade direto na API. Nunca
 *    inclua passwordHash.
 */
public record UserResponse() {
}
