package com.empresa.paymentservice.application.usecase;

import org.springframework.stereotype.Service;

import com.empresa.paymentservice.domain.models.Account;
import com.empresa.paymentservice.domain.port.input.AccountServicePort;
import com.empresa.paymentservice.domain.port.output.AccountRepositoryPort;


@Service
public class AccountUseCase implements AccountServicePort {

    private final AccountRepositoryPort accountRepositoryPort;

    public AccountUseCase(AccountRepositoryPort accountRepositoryPort) {
        this.accountRepositoryPort = accountRepositoryPort;
    }

    @Override
    public Account getAccountById(Long id) {

        return accountRepositoryPort.getAccountById(id);

    }

    @Override
    public Account createAccount(Account account) {
        return accountRepositoryPort.createAccount(account);
    }

    @Override
    public Account updateAccount(Long id, Account account) {
        return accountRepositoryPort.updateAccount(id, account);
    }

    @Override
    public Account deleteAccount(Long id) {
        return accountRepositoryPort.deleteAccount(id);

    }

}