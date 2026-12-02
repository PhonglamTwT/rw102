package org.example;

import org.example.entity.Account;
import org.example.entity.Department;
import org.example.entity.Group;
import org.example.entity.GroupAccount;
import org.example.repository.IAccountRepository;
import org.example.repository.IDepartmentRepository;
import org.example.repository.IGroupAccountRepository;
import org.example.repository.IGroupRepository;
import org.example.repository.impl.AccountRepositoryImpl;
import org.example.repository.impl.DepartmentRepositoryImpl;
import org.example.repository.impl.GroupAccountImpl;
import org.example.repository.impl.GroupRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        IAccountRepository accountRepository = new AccountRepositoryImpl();
        IDepartmentRepository departmentRepository = new DepartmentRepositoryImpl();
        IGroupRepository groupRepository = new GroupRepositoryImpl();
        IGroupAccountRepository groupAccountRepository = new GroupAccountImpl();

        List<Account> accounts = new ArrayList<>();
        Account account = new Account();
        List<Department> departments = new ArrayList<>();
        Department department = new Department();
        List<Group> groups = new ArrayList<>();
        Group group = new Group();
        List<GroupAccount> groupAccounts = new ArrayList<>();
        GroupAccount groupAccount = new GroupAccount();


        //CRUD ACCOUHT
//        accounts = accountRepository.findAll();
//        accounts = accountRepository.findByName("Lâm Gia Phong");
//        account = accountRepository.findById(1);
//        accountRepository.create(account);
//        accountRepository.update(account);
//        accountRepository.delete(5);

        //CRUD DEPARTMENT
//        departments =  departmentRepository.findAll();
//        departments = departmentRepository.findByName("E");
//        department = departmentRepository.findById(1);
//        departmentRepository.create(department);
//        departmentRepository.update(department);
//        departmentRepository.delete();

        //CRUD GROUP
//        groups = groupRepository.findAll();
//        groupRepository.findByName("Core Architecture");
//        groupRepository.findById(1);
//        groupRepository.create(group);
//        groupRepository.update(group);
//        groupRepository.delete(1);

        //CRUD GROUPACCOUNT
//        groupAccounts = groupAccountRepository.findAll();
//        groupAccounts = groupAccountRepository.findByGroupId(1);
//        groupAccounts = groupAccountRepository.findByAccountId(1);
//        groupAccount = groupAccountRepository.findById(1);
//        groupAccountRepository.create(groupAccount);
//        groupAccountRepository.update(groupAccount);
//        groupAccountRepository.delete(1);
    }
}
