package com.fintrack.account;

import com.fintrack.shared.entity.BaseEntity;
import com.fintrack.user.User;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

/*
 * FT-104 | Entidade da tabela accounts (corrente, poupança, carteira).
 *
 * O saldo atual não é guardado: é calculado (saldo inicial + receitas - despesas).
 */
@Entity
@Table(name = "accounts")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Account extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Setter
    @Column(nullable = false, length = 100)
    private String name;

    @Setter
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private AccountType type;

    @Setter
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal initialBalance;

    public Account(User user, String name, AccountType type, BigDecimal initialBalance) {
        this.user = user;
        this.name = name;
        this.type = type;
        this.initialBalance = initialBalance;
    }
}
