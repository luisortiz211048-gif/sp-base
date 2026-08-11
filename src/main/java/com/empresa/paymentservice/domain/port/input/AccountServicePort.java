package com.empresa.paymentservice.domain.port.input;

import com.empresa.paymentservice.domain.models.Account;

/**
 * AccountServicePort
 */
public interface AccountServicePort {

    Account getAccountById(Long id);

    Account createAccount(Account account);

    Account updateAccount(Long id, Account account);

    Account deleteAccount(Long id);

}