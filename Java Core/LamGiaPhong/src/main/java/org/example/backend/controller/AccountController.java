package org.example.backend.controller;

import org.example.backend.repository.IAccountRepository;
import org.example.backend.service.IAccountService;
import org.example.backend.service.impl.AccountServiceImpl;
import org.example.entity.Account;

public class AccountController {
    private IAccountService accountService;
    public AccountController() {
        accountService = new AccountServiceImpl();
    }

    public Account login(String email, String password) {
        return accountService.login(email, password);
    }
}
