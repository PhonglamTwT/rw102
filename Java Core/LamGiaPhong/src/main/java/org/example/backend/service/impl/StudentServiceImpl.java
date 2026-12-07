package org.example.backend.service.impl;

import org.example.backend.repository.IStudentRepository;
import org.example.backend.repository.impl.StudentRepositoryImpl;
import org.example.backend.service.IStudentService;
import org.example.entity.Student;

import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private IStudentRepository studentRepository;
    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public boolean existsByEmail(String email) {
        return studentRepository.existsByEmail(email);
    }

    @Override
    public boolean create(Student student) {
        return studentRepository.create(student);
    }

    @Override
    public boolean updateMajor(int studentId, int majorId) {
        return studentRepository.updateMajor(studentId, majorId);
    }

    @Override
    public boolean deleteById(int studentId) {
        return studentRepository.deleteById(studentId);
    }

    @Override
    public List<Student> findByMajorName(String majorName) {
        return studentRepository.findByMajorName(majorName);
    }

    @Override
    public Student findById(int studentId) {
        return studentRepository.findById(studentId);
    }
}
