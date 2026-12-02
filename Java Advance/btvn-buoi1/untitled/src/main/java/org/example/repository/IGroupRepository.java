package org.example.repository;

import org.example.entity.Group;

import java.util.List;

public interface IGroupRepository {
    List<Group> findAll();
    List<Group> findByName(String name);
    Group findById(int id);
    void create(Group group);
    void update(Group group);
    void delete(int id);
}
