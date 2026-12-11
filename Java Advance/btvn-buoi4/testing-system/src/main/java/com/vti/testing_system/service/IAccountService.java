package com.vti.testing_system.service;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;

import java.util.List;

public interface IAccountService {
    List<AccountDTO> findAll();

    AccountDTO findById(Integer id);

    List<AccountDTO> searchByName(String keyword);

    void deleteById(Integer id);

    void create(AccountForm form);

    void update(Integer id, AccountForm form);
}