package org.example.repository;

import org.example.entity.GroupAccount;

import java.util.List;

public interface IGroupAccountRepository {
    List<GroupAccount> findAll();
    List<GroupAccount> findByGroupId(int groupId);
    List<GroupAccount> findByAccountId(int accountId);
    GroupAccount findById(int id);
    void create(GroupAccount groupAccount);
    void update(GroupAccount groupAccount);
    void delete(int id);
}
