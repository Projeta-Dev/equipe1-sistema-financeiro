package com.fintrack.dashboard;

/*
 * FT-202 | Somas para o dashboard. Só leitura: não grava nada.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true). Dependências: TransactionRepository e
 *    AccountRepository.
 * 2. FT-202 summary(userId, YearMonth month): some receitas e despesas do mês (month.atDay(1) até
 *    month.atEndOfMonth()). balance = saldos iniciais das contas + todas as receitas - todas as despesas até o
 *    fim do mês.
 * 3. FT-203 expensesByCategory(userId, month): despesas do mês somadas por categoria, do maior para o menor.
 * 4. FT-302 monthlyEvolution(userId, int months): receitas e despesas dos últimos N meses. Mês sem lançamento
 *    aparece com zero.
 *
 * Dica: para somar BigDecimal: stream().map(Transaction::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add).
 *       Para agrupar: Collectors.groupingBy.
 */
public class DashboardService {
}
