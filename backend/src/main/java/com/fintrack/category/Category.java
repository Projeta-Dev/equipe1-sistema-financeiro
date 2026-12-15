package com.fintrack.category;

/*
 * FT-103 | Entidade da tabela categories (Alimentação, Salário...).
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "categories") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. user: User, com @ManyToOne(fetch = FetchType.LAZY, optional = false) e @JoinColumn(name = "user_id",
 *    nullable = false). É o dono do registro.
 * 3. name: String, @Column(nullable = false, length = 60).
 * 4. type: TransactionType, com @Enumerated(EnumType.STRING) e @Column(nullable = false, length = 10).
 * 5. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class Category {
}
