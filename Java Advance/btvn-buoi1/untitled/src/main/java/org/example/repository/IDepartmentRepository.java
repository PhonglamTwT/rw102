package org.example.repository;

import org.example.entity.Department;

import java.util.List;

public interface IDepartmentRepository {
    List<Department> findAll();
    List<Department> findByName(String name);
    Department findById(int id);
    void create(Department department);
    void update(Department department);
    void delete(int id);
}
