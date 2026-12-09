package com.vti.testing_system.service;

import com.vti.testing_system.entity.Account;

import java.util.List;

public interface IAccountService {
    List<Account> findAll();

    Account findById(Integer id);

    List<Account> searchByName(String keyword);

    void deleteById(Integer id);

    void create(Account account);

    void update(Integer id, Account account);
}