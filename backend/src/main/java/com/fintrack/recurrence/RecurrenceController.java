package com.fintrack.recurrence;

/*
 * FT-501 | Rotas de /recurrences.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/recurrences").
 * 2. Crie as rotas com @GetMapping, @PostMapping (@ResponseStatus(HttpStatus.CREATED)), @PutMapping e
 *    @DeleteMapping (@ResponseStatus(HttpStatus.NO_CONTENT)). O corpo chega com @Valid @RequestBody e o usuário
 *    com @AuthenticationPrincipal Jwt jwt. Cada método só chama o service, passando CurrentUser.id(jwt).
 * 3. Rotas: GET /, GET /{id}, POST /, PUT /{id}, DELETE /{id}.
 *
 * Dica: O controller não tem regra nenhuma. Se aparecer um if aqui, ele provavelmente pertence ao service.
 */
public class RecurrenceController {
}
