package com.vti.testing_system.controller;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class AccountController {

    @Autowired
    private IAccountService accountService;

    @GetMapping("api/v1/accounts")
    public List<AccountDTO> findAll() {
        return accountService.findAll();
    }

    @GetMapping("api/v1/accounts/{acc-id}")
    public AccountDTO findById(@PathVariable(name = "acc-id") Integer id) {
        return accountService.findById(id);
    }

    @GetMapping("api/v1/accounts/search")
    public List<AccountDTO> search(@RequestParam(name = "keyword") String keyword) {
        return accountService.searchByName(keyword);
    }

    @DeleteMapping("api/v1/accounts/{acc-id}")
    public void deleteById(@PathVariable(name = "acc-id") Integer id) {
        accountService.deleteById(id);
    }

    @PostMapping("api/v1/accounts")
    public void create(@RequestBody AccountForm form) {
        accountService.create(form);
    }

    @PutMapping("api/v1/accounts/{acc-id}")
    public void update(@PathVariable(name = "acc-id") Integer id, @RequestBody AccountForm form) {
        accountService.update(id, form);
    }
}