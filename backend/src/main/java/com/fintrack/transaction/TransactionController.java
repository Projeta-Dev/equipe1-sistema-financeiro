package com.fintrack.transaction;

/*
 * FT-201 | Rotas de /transactions.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/transactions").
 * 2. Crie as rotas com @GetMapping, @PostMapping (@ResponseStatus(HttpStatus.CREATED)), @PutMapping e
 *    @DeleteMapping (@ResponseStatus(HttpStatus.NO_CONTENT)). O corpo chega com @Valid @RequestBody e o usuário
 *    com @AuthenticationPrincipal Jwt jwt. Cada método só chama o service, passando CurrentUser.id(jwt).
 * 3. Rotas: GET /, GET /{id}, POST /, PUT /{id}, DELETE /{id}.
 * 4. FT-301: no GET /, receba os filtros com @RequestParam(required = false); datas com @DateTimeFormat(iso =
 *    DateTimeFormat.ISO.DATE).
 * 5. FT-303: GET /export devolve ResponseEntity<String> com o header Content-Disposition: attachment;
 *    filename="transacoes.csv" e o tipo text/csv.
 *
 * Dica: O controller não tem regra nenhuma. Se aparecer um if aqui, ele provavelmente pertence ao service.
 */
public class TransactionController {
}
