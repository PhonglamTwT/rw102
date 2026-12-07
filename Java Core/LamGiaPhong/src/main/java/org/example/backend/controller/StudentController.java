package org.example.backend.controller;

import org.example.backend.service.IStudentService;
import org.example.backend.service.impl.StudentServiceImpl;
import org.example.entity.Student;

import java.util.List;

public class StudentController {
    private IStudentService studentService;
    public StudentController() {
        this.studentService = new StudentServiceImpl();
    }

    public List<Student> findAll() {
        return studentService.findAll();

    }

    public boolean existsByEmail(String email) {
        return studentService.existsByEmail(email);
    }

    public boolean create(Student student) {
        return studentService.create(student);
    }

    public boolean updateMajor(int studentId, int majorId) {
        return studentService.updateMajor(studentId, majorId);
    }

    public boolean deleteById(int studentId) {
        return  studentService.deleteById(studentId);
    }

    public List<Student> findByMajorName(String majorName) {
        return studentService.findByMajorName(majorName);
    }

    public Student findById(int studentId) {
        return studentService.findById(studentId);
    }
}
