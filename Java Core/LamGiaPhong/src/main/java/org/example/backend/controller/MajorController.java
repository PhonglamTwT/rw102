package org.example.backend.controller;

import org.example.backend.service.IMajorService;
import org.example.backend.service.impl.MajorServiceImpl;
import org.example.entity.Major;

import java.util.List;

public class MajorController {
    private IMajorService majorService;
    public MajorController() {
        this.majorService = new MajorServiceImpl();
    }
    public List<Major> findAll() {
        return majorService.findAll();
    }

    public Major findById(int majorId) {
        return majorService.findById(majorId);
    }

    public Major findByName(String majorNameInput) {
        return majorService.findByName(majorNameInput);
    }
}
