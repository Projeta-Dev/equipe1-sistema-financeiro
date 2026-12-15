package com.fintrack.budget;

/*
 * FT-401 | Regras do orçamento.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: BudgetRepository, CategoryRepository,
 *    TransactionRepository, AlertRepository e UserRepository.
 * 2. findAllByMonth(userId, YearMonth month), findById, create, update (só o limite muda) e delete. Busque
 *    sempre com findByIdAndUserId(id, userId). Vazio = ResourceNotFoundException (404).
 * 3. create: a categoria tem que ser do usuário e do tipo EXPENSE (senão BusinessRuleException); se já houver
 *    orçamento da categoria no mês, ConflictException.
 * 4. Método privado spentInMonth(userId, categoryId, month): soma das despesas da categoria no mês.
 * 5. FT-402 checkBudgetAlert(userId, categoryId, month): se houver orçamento e o gasto passar do limite, salve
 *    Alert.budgetExceeded(...), só se ainda não existir alerta para esse orçamento.
 *
 * Dica: compare BigDecimal com compareTo, nunca com > ou equals.
 */
public class BudgetService {
}
