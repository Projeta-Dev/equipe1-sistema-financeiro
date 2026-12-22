package com.fintrack.account;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/*
 * FT-104 | Consultas da tabela accounts.
 */
public interface AccountRepository extends JpaRepository<Account, Long> {

    List<Account> findAllByUserIdOrderByNameAsc(Long userId);

    Optional<Account> findByIdAndUserId(Long id, Long userId);
}
