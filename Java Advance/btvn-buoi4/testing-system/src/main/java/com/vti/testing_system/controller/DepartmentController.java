package com.vti.testing_system.controller;

import com.vti.testing_system.entity.Department;
import com.vti.testing_system.service.IDepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
public class DepartmentController {
    @Autowired
    private IDepartmentService departmentService; // new DepartmentServiceImpl()

    @GetMapping("api/v1/departments")
    public List<Department>  findAll() {
        return departmentService.findAll();
    }

    @GetMapping("api/v1/departments/{dep-id}")
    public Department findById(@PathVariable(name =  "dep-id") Integer id) {
        return departmentService.findById(id);
    }


    @GetMapping("api/v1/departments/search")
    public List<Department> findByName(@RequestParam(name =  "name") String name) {
        return departmentService.findByName(name);
    }

    @DeleteMapping("api/v1/departments/{dep-id}")
    public void deleleById(@PathVariable(name =  "dep-id") Integer id) {
        departmentService.deleteById(id);
    }

    @PostMapping("api/v1/departments")
    public void create(@RequestBody Department department) {
        departmentService.create(department);
    }

    @PutMapping("api/v1/departments/{department-id}")
    public void update(@PathVariable(name = "department-id") Integer id,@RequestBody Department department) {
        departmentService.update(id, department);
    }

}

