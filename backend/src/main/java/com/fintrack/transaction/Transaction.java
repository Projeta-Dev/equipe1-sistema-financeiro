package com.fintrack.transaction;

/*
 * FT-201 | Entidade da tabela transactions: cada receita ou despesa.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "transactions") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. account: Account e category: Category, cada um com @ManyToOne(fetch = FetchType.LAZY, optional = false) e
 *    @JoinColumn (account_id e category_id, nullable = false).
 * 4. type: TransactionType (STRING, length 10); amount: BigDecimal (precision 14, scale 2); transactionDate:
 *    LocalDate; description: String (length 255, opcional).
 * 5. FT-501 acrescenta recurrence: Recurrence, @ManyToOne(fetch = FetchType.LAZY) e @JoinColumn(name =
 *    "recurrence_id"). Preenchido só quando a transação vem de uma recorrência.
 * 6. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 *
 * Dica: amount é sempre positivo; o type diz se soma ou subtrai. Dinheiro sempre em BigDecimal com
 *       @Column(precision = 14, scale = 2). Nunca double.
 */
public class Transaction {
}
