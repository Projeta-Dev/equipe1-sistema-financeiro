package com.fintrack.shared.security;

/*
 * FT-102 | Atalho para ler o id do usuário logado.
 *
 * O que fazer:
 * 1. Construtor privado (ninguém instancia a classe).
 * 2. Método public static Long id(Jwt jwt) que devolve Long.valueOf(jwt.getSubject()).
 *
 * Dica: nos controllers, receba o parâmetro @AuthenticationPrincipal Jwt jwt e chame CurrentUser.id(jwt). Nunca
 *       aceite o id do usuário vindo do corpo ou da URL.
 */
public final class CurrentUser {
}
