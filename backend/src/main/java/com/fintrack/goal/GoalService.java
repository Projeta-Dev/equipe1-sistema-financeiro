package com.fintrack.goal;

/*
 * FT-403 | Regras das metas.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: GoalRepository e UserRepository.
 * 2. findAll, findById, create, update e delete. Busque sempre com findByIdAndUserId(id, userId). Vazio =
 *    ResourceNotFoundException (404).
 * 3. contribute(id, ContributionRequest, userId): busque a meta e chame addContribution.
 * 4. progresso = savedAmount / targetAmount * 100, arredondado para baixo e limitado a 100.
 *
 * Dica: divisão de BigDecimal: savedAmount.multiply(BigDecimal.valueOf(100)).divide(targetAmount, 0,
 *       RoundingMode.DOWN).
 */
public class GoalService {
}
