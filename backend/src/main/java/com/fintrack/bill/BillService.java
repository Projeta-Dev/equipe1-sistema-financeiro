package com.fintrack.bill;

/*
 * FT-502 | Regras das contas a pagar.
 *
 * O que fazer:
 * 1. Coloque @Service e @Transactional(readOnly = true) na classe, e @Transactional nos métodos que gravam.
 *    Receba os repositories pelo construtor. Dependências: BillRepository, CategoryRepository,
 *    AccountRepository, TransactionRepository, AlertRepository e UserRepository.
 * 2. findAll, findById, create, update (conta já paga não muda) e delete. Busque sempre com
 *    findByIdAndUserId(id, userId). Vazio = ResourceNotFoundException (404).
 * 3. pay(id, BillPaymentRequest, userId): se já paga, ConflictException; senão crie uma Transaction EXPENSE com
 *    o valor da conta, salve e chame bill.markAsPaid(paidOn, transaction).
 * 4. FT-503 int generateDueReminders(LocalDate today): contas em aberto que vencem de hoje até hoje + 3 dias;
 *    para cada uma sem alerta, salve Alert.billDue(...). Devolva quantos criou.
 */
public class BillService {
}
