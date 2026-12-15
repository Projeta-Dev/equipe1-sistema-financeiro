package com.fintrack.account;

/*
 * FT-104 | Consultas da tabela accounts.
 *
 * O que fazer:
 * 1. Interface que estende JpaRepository<Account, Long>. O Spring escreve o SQL a partir do nome do método.
 * 2. List<Account> findAllByUserIdOrderByNameAsc(Long userId) e Optional<Account> findByIdAndUserId(Long id,
 *    Long userId).
 */
public interface AccountRepository {
}
