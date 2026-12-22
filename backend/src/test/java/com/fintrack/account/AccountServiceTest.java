package com.fintrack.account;

import com.fintrack.account.dto.AccountRequest;
import com.fintrack.account.dto.AccountResponse;
import com.fintrack.shared.exception.ResourceNotFoundException;
import com.fintrack.user.User;
import com.fintrack.user.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/*
 * FT-104 | Testes unitários do AccountService.
 *
 * TODO (depois do FT-201): caso "conta com transações não pode ser apagada".
 */
@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

    private static final Long USER_ID = 1L;

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AccountService accountService;

    @Test
    void createSalvaContaParaOUsuario() {
        // given
        User user = mock(User.class);
        AccountRequest request = new AccountRequest("Nubank", AccountType.CHECKING, new BigDecimal("150.00"));
        when(userRepository.getReferenceById(USER_ID)).thenReturn(user);
        when(accountRepository.save(any(Account.class))).thenAnswer(inv -> inv.getArgument(0));

        // when
        AccountResponse response = accountService.create(request, USER_ID);

        // then
        ArgumentCaptor<Account> captor = ArgumentCaptor.forClass(Account.class);
        verify(accountRepository).save(captor.capture());
        assertThat(captor.getValue().getUser()).isSameAs(user);
        assertThat(response.name()).isEqualTo("Nubank");
        assertThat(response.type()).isEqualTo(AccountType.CHECKING);
        assertThat(response.initialBalance()).isEqualByComparingTo("150.00");
    }

    @Test
    void findAllDevolveContasDoUsuario() {
        // given
        Account account = new Account(mock(User.class), "Carteira", AccountType.WALLET, BigDecimal.ZERO);
        when(accountRepository.findAllByUserIdOrderByNameAsc(USER_ID)).thenReturn(List.of(account));

        // when
        List<AccountResponse> result = accountService.findAll(USER_ID);

        // then
        assertThat(result).extracting(AccountResponse::name).containsExactly("Carteira");
    }

    @Test
    void contaDeOutroUsuarioDa404() {
        // given
        when(accountRepository.findByIdAndUserId(99L, USER_ID)).thenReturn(Optional.empty());

        // when / then
        assertThrows(ResourceNotFoundException.class, () -> accountService.findById(99L, USER_ID));
    }

    @Test
    void updateAlteraOsCampos() {
        // given
        Account account = new Account(mock(User.class), "Antiga", AccountType.CHECKING, BigDecimal.ZERO);
        when(accountRepository.findByIdAndUserId(5L, USER_ID)).thenReturn(Optional.of(account));
        AccountRequest request = new AccountRequest("Poupança", AccountType.SAVINGS, new BigDecimal("10.50"));

        // when
        AccountResponse response = accountService.update(5L, request, USER_ID);

        // then
        assertThat(response.name()).isEqualTo("Poupança");
        assertThat(response.type()).isEqualTo(AccountType.SAVINGS);
        assertThat(response.initialBalance()).isEqualByComparingTo("10.50");
    }

    @Test
    void deleteApagaContaDoUsuario() {
        // given
        Account account = new Account(mock(User.class), "Carteira", AccountType.WALLET, BigDecimal.ZERO);
        when(accountRepository.findByIdAndUserId(5L, USER_ID)).thenReturn(Optional.of(account));

        // when
        accountService.delete(5L, USER_ID);

        // then
        verify(accountRepository).delete(account);
    }

    @Test
    void deleteDeContaDeOutroUsuarioDa404() {
        // given
        when(accountRepository.findByIdAndUserId(5L, USER_ID)).thenReturn(Optional.empty());

        // when / then
        assertThrows(ResourceNotFoundException.class, () -> accountService.delete(5L, USER_ID));
        verify(accountRepository, never()).delete(any());
    }
}
