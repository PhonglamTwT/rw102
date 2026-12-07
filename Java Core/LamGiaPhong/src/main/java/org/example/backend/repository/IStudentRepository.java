package org.example.backend.repository;

import org.example.entity.Student;

import java.util.List;

public interface IStudentRepository {
    List<Student> findAll();

    boolean existsByEmail(String email);

    boolean create(Student student);

    boolean updateMajor(int studentId, int majorId);

    boolean deleteById(int studentId);

    List<Student> findByMajorName(String majorName);

    Student findById(int studentId);
}
