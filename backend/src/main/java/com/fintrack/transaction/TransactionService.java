package com.fintrack.transaction;

/*
 * FT-201 | Regras das transações.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: TransactionRepository, AccountRepository,
 *    CategoryRepository, UserRepository e, no FT-402, BudgetService.
 * 2. create(request, userId): busque conta e categoria com findByIdAndUserId (404 se não forem do usuário); se
 *    category.getType() for diferente de request.type(), lance BusinessRuleException; salve.
 * 3. findAll(userId, filter), findById, update e delete. Busque sempre com findByIdAndUserId(id, userId). Vazio
 *    = ResourceNotFoundException (404).
 * 4. FT-301: no findAll, aplique os filtros preenchidos (período no repository, o resto com stream().filter).
 * 5. FT-303: String exportCsv(userId, filter) reaproveita o findAll e monta o texto com StringBuilder:
 *    cabeçalho data;descricao;valor;tipo;categoria e uma linha por transação.
 * 6. FT-402: depois de salvar uma despesa, chame budgetService.checkBudgetAlert(userId, categoryId,
 *    YearMonth.from(data)).
 */
public class TransactionService {
}
