package org.example.backend.service;

import org.example.entity.Account;

public interface IAccountService {
    Account login(String email, String password);
}
