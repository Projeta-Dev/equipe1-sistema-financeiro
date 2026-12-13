package com.fintrack.user;

/*
 * FT-101 | Entidade da tabela users.
 *
 * O que fazer:
 * 1. Coloque @Entity e @Table(name = "users") e faça extends BaseEntity (que já traz id e createdAt).
 * 2. name: String, @Column(nullable = false, length = 100).
 * 3. email: String, @Column(nullable = false, unique = true, length = 150).
 * 4. passwordHash: String, @Column(nullable = false, length = 100). Guarda o hash BCrypt, nunca a senha pura.
 * 5. role: Role, com @Enumerated(EnumType.STRING) e @Column(nullable = false, length = 20).
 * 6. FT-602 acrescenta parent: User, com @ManyToOne(fetch = FetchType.LAZY) e @JoinColumn(name = "parent_id").
 *    É o responsável do perfil infantil.
 * 7. Crie um construtor vazio protected (exigido pelo JPA), um construtor público com os campos obrigatórios,
 *    getters e os setters que o service vai usar.
 */
public class User {
}
