package com.fintrack.user;

/*
 * FT-101 | Rota GET /users/me.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/users").
 * 2. Método @GetMapping("/me") que recebe @AuthenticationPrincipal Jwt jwt e chama
 *    userService.getProfile(CurrentUser.id(jwt)).
 *
 * Dica: esta rota só funciona depois do FT-102, porque precisa do token.
 */
public class UserController {
}
