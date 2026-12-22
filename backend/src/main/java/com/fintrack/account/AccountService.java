package com.fintrack.account;

import com.fintrack.account.dto.AccountRequest;
import com.fintrack.account.dto.AccountResponse;
import com.fintrack.shared.exception.ResourceNotFoundException;
import com.fintrack.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/*
 * FT-104 | Regras das contas.
 *
 * TODO (depois do FT-201): no delete, lançar ConflictException se a conta tiver transações
 *      (TransactionRepository.existsByAccountId).
 */
@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public List<AccountResponse> findAll(Long userId) {
        return accountRepository.findAllByUserIdOrderByNameAsc(userId).stream()
                .map(AccountResponse::from)
                .toList();
    }

    public AccountResponse findById(Long id, Long userId) {
        return AccountResponse.from(getOwned(id, userId));
    }

    @Transactional
    public AccountResponse create(AccountRequest request, Long userId) {
        Account account = new Account(
                userRepository.getReferenceById(userId),
                request.name(),
                request.type(),
                request.initialBalance());
        return AccountResponse.from(accountRepository.save(account));
    }

    @Transactional
    public AccountResponse update(Long id, AccountRequest request, Long userId) {
        Account account = getOwned(id, userId);
        account.setName(request.name());
        account.setType(request.type());
        account.setInitialBalance(request.initialBalance());
        return AccountResponse.from(account);
    }

    @Transactional
    public void delete(Long id, Long userId) {
        Account account = getOwned(id, userId);
        accountRepository.delete(account);
    }

    private Account getOwned(Long id, Long userId) {
        return accountRepository.findByIdAndUserId(id, userId)
                .orElseThrow(() -> new ResourceNotFoundException("Conta", id));
    }
}
