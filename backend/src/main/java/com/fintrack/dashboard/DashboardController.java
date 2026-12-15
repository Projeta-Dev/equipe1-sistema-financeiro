package com.fintrack.dashboard;

/*
 * FT-202 | Rotas de /dashboard.
 *
 * O que fazer:
 * 1. Coloque @RestController e @RequestMapping("/dashboard").
 * 2. FT-202: GET /summary?month=2026-12, recebendo @RequestParam YearMonth month.
 * 3. FT-203: GET /expenses-by-category?month=2026-12.
 * 4. FT-302: GET /monthly-evolution?months=6, com @RequestParam(defaultValue = "6") int months.
 * 5. Todas recebem @AuthenticationPrincipal Jwt jwt e passam CurrentUser.id(jwt) ao service.
 *
 * Dica: O controller não tem regra nenhuma. Se aparecer um if aqui, ele provavelmente pertence ao service.
 */
public class DashboardController {
}
