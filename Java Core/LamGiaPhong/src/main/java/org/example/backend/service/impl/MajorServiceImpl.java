package org.example.backend.service.impl;

import org.example.backend.repository.IMajorRepository;
import org.example.backend.repository.impl.MajorRepositoryImpl;
import org.example.backend.service.IMajorService;
import org.example.entity.Major;

import java.util.List;

public class MajorServiceImpl implements IMajorService {
    private IMajorRepository majorRepository;
    public MajorServiceImpl() {
        this.majorRepository = new MajorRepositoryImpl();
    }

    @Override
    public List<Major> findAll() {
        return majorRepository.findAll();
    }

    @Override
    public Major findById(int majorId) {
        return majorRepository.findById(majorId);
    }

    @Override
    public Major findByName(String majorNameInput) {
        return majorRepository.findByName(majorNameInput);
    }
}
