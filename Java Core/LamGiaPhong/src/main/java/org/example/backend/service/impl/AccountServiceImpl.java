package org.example.backend.service.impl;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.repository.impl.AccountRepositoryImpl;
import org.example.backend.service.IAccountService;
import org.example.entity.Account;

public class AccountServiceImpl implements IAccountService {
    private IAccountRepository accountRepository;
    public AccountServiceImpl() {
        this.accountRepository = new AccountRepositoryImpl();
    }

    @Override
    public Account login(String email, String password) {
        return accountRepository.login(email, password);
    }
}
