package com.fintrack.bill;

/*
 * FT-502 | Entidade da tabela bills: conta a pagar com vencimento.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "bills") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. description: String (length 255); amount: BigDecimal; dueDate: LocalDate; paid: boolean (começa false);
 *    paidOn: LocalDate (opcional).
 * 4. category: Category, @ManyToOne(fetch = FetchType.LAZY), opcional.
 * 5. paymentTransaction: Transaction, @OneToOne(fetch = FetchType.LAZY) e @JoinColumn(name = "transaction_id",
 *    unique = true), opcional: a despesa criada no pagamento.
 * 6. Método markAsPaid(LocalDate paidOn, Transaction transaction) preenche paid, paidOn e paymentTransaction.
 * 7. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Bill {
}
