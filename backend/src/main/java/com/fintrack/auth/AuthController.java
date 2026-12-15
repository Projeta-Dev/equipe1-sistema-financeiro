package com.fintrack.auth;

/*
 * FT-101 e FT-102 | Rotas públicas /auth/register e /auth/login.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/auth").
 * 2. FT-101: @PostMapping("/register") com @ResponseStatus(HttpStatus.CREATED), recebendo @Valid @RequestBody
 *    RegisterRequest.
 * 3. FT-102: @PostMapping("/login") recebendo @Valid @RequestBody LoginRequest.
 *
 * Dica: estas são as únicas rotas sem token, por isso não recebem Jwt.
 */
public class AuthController {
}
