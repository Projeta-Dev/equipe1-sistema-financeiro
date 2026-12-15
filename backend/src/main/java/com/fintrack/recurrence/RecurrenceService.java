package com.fintrack.recurrence;

/*
 * FT-501 | Regras das recorrências.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: RecurrenceRepository, AccountRepository,
 *    CategoryRepository, TransactionRepository e UserRepository.
 * 2. findAll, findById, create e update. Busque sempre com findByIdAndUserId(id, userId). Vazio =
 *    ResourceNotFoundException (404). Confira se o tipo da categoria bate e se endDate não é antes de
 *    startDate.
 * 3. delete: não apague (as transações geradas continuam). Use setActive(false).
 * 4. int generateDueTransactions(LocalDate today): para cada recorrência vencida, enquanto nextDate <= today,
 *    crie a Transaction (com setRecurrence) se ela ainda não existir naquele dia e avance nextDate com
 *    frequency.next(...). Passou do endDate: desative. Devolva quantas criou.
 *
 * Dica: o banco tem UNIQUE (recurrence_id, transaction_date): rodar duas vezes no mesmo dia não duplica.
 */
public class RecurrenceService {
}
