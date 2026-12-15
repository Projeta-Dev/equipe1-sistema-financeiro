package com.fintrack.account;

/*
 * FT-104 | Entidade da tabela accounts (corrente, poupança, carteira).
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "accounts") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. name: String, @Column(nullable = false, length = 100).
 * 4. type: AccountType, com @Enumerated(EnumType.STRING) e @Column(nullable = false, length = 20).
 * 5. initialBalance: BigDecimal, @Column(nullable = false, precision = 14, scale = 2).
 * 6. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 *
 * Dica: o saldo atual não é guardado: é calculado (saldo inicial + receitas - despesas). Dinheiro sempre em
 *       BigDecimal com @Column(precision = 14, scale = 2). Nunca double.
 */
public class Account {
}
