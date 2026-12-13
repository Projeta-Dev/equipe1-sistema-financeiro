package com.fintrack.bill;

/*
 * FT-502 | Rotas de /bills.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/bills").
 * 2. Crie as rotas com @GetMapping, @PostMapping (@ResponseStatus(HttpStatus.CREATED)), @PutMapping e
 *    @DeleteMapping (@ResponseStatus(HttpStatus.NO_CONTENT)). O corpo chega com @Valid @RequestBody e o usuário
 *    com @AuthenticationPrincipal Jwt jwt. Cada método só chama o service, passando CurrentUser.id(jwt).
 * 3. Rotas: GET /, GET /{id}, POST /, PUT /{id}, DELETE /{id} e POST /{id}/payment.
 *
 * Dica: O controller não tem regra nenhuma. Se aparecer um if aqui, ele provavelmente pertence ao service.
 */
public class BillController {
}
