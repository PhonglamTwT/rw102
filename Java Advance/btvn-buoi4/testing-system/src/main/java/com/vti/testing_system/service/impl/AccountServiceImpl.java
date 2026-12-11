package com.vti.testing_system.service.impl;

import com.vti.testing_system.dto.AccountDTO;
import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.entity.Position;
import com.vti.testing_system.form.AccountForm;
import com.vti.testing_system.repository.IAccountRepository;
import com.vti.testing_system.repository.IDepartmentRepository;
import com.vti.testing_system.repository.IPositionRepository;
import com.vti.testing_system.service.IAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.sql.ClientInfoStatus;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class AccountServiceImpl implements IAccountService {

    @Autowired
    private IAccountRepository accountRepository;

    @Autowired
    private IDepartmentRepository departmentRepository;

    @Autowired
    private IPositionRepository positionRepository;

    @Override
    public List<AccountDTO> findAll() {
//        List<Account> accounts = accountRepository.findAll();
        // chuyển từ list<Account> -> list<AccountDTO>
        return accountRepository.findAll().stream().map(AccountDTO::new).toList();
    }

    @Override
    public AccountDTO findById(Integer id) {
        Account account = accountRepository.findById(id).orElse(null);
        if (Objects.nonNull(account)) {
            return new AccountDTO(account);
        }
        return null;
    }

    @Override
    public List<AccountDTO> searchByName(String keyword) {
        List<Account> accounts = accountRepository.findByUsernameContainsOrFullNameContains(keyword, keyword);
        // chuyển từ list<Account> -> list<AccountDTO>
        List<AccountDTO> accountDTOS = accounts.stream().map(acc -> new AccountDTO(acc)).toList();
        return accountDTOS;
    }


    @Override
    public void deleteById(Integer id) {
        accountRepository.deleteById(id);
    }

    @Override
    public void create(AccountForm form) {
        // tạo ra 1 account từ form
        Account account = new Account();
        account.setUsername(form.getUsername());
        account.setFullName(form.getFullName());
        account.setEmail(form.getEmail());
        //department, position tìm theo id đưa vào o form
        if (form.getDepartmentId() != null) {
            Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
            if (department != null) {
                account.setDepartment(department);
            } else {
                throw new RuntimeException("Department ID không tồn tại");
            }
        }
        if(form.getPositionId() != null) {
            Position position = positionRepository.findById(form.getPositionId()).orElse(null);
            if (position != null) {
                account.setPosition(position);
            } else {
                throw new RuntimeException("Position ID không tồn tại");
            }
        }
        // lưu lại
        accountRepository.save(account);// tạo mới
    }

    @Override
    public void update(Integer id, AccountForm form) {
        if (accountRepository.existsById(id)) {
            // tạo ra 1 account từ form
            Account account = accountRepository.findById(id).orElse(null);
            account.setUsername(form.getUsername());
            account.setFullName(form.getFullName());
            account.setEmail(form.getEmail());
            //department, position tìm theo id đưa vào o form
            if (form.getDepartmentId() != null) {
                Department department = departmentRepository.findById(form.getDepartmentId()).orElse(null);
                if (department != null) {
                    account.setDepartment(department);
                } else {
                    throw new RuntimeException("Department ID không tồn tại");
                }
            }
            if(form.getPositionId() != null) {
                Position position = positionRepository.findById(form.getPositionId()).orElse(null);
                if (position != null) {
                    account.setPosition(position);
                } else {
                    throw new RuntimeException("Position ID không tồn tại");
                }
            }
            // lưu lại
            accountRepository.save(account);// lưu lại
        } else {
            throw new RuntimeException("Account not found");
        }
    }
}