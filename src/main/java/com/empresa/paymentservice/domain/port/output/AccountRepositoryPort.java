package com.empresa.paymentservice.domain.port.output;

import com.empresa.paymentservice.domain.models.Account;

/**
 * AccountRepositoryPort
 */
public interface AccountRepositoryPort {

    Account getAccountById(Long id);

    Account createAccount(Account account);

    Account updateAccount(Long id, Account account);

    Account deleteAccount(Long id);
}