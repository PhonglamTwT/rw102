package org.example.backend.repository;

import org.example.entity.Account;

public interface IAccountRepository {
    Account login(String email, String password);
}
