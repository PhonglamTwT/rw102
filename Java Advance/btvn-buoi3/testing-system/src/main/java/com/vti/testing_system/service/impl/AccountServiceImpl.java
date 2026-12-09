package com.vti.testing_system.service.impl;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.repository.IAccountRepository;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private IAccountRepository accountRepository;

    @Override
    public List<Account> findAll() {
        return accountRepository.findAll();
    }

    @Override
    public Account findById(Integer id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    @Override
    public List<Account> searchByName(String keyword) {
        return accountRepository.findByUsernameContainsOrFullNameContains(keyword, keyword);
    }

    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void create(Account account) {
        accountRepository.save(account);
    }

    @Override
    public void update(Integer id, Account account) {
        if (accountRepository.existsById(id)) {
            Account oldAccount = accountRepository.findById(id).get();
            oldAccount.setEmail(account.getEmail());
            oldAccount.setFullName(account.getFullName());
            oldAccount.setUsername(account.getUsername());
            oldAccount.setDepartment(account.getDepartment());
            oldAccount.setPosition(account.getPosition());
            accountRepository.save(oldAccount);
        } else {
            throw new RuntimeException("Account not found");
        }
    }
}