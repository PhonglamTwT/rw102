package org.example.backend.service;

import org.example.entity.Major;

import java.util.List;

public interface IMajorService {
    List<Major> findAll();

    Major findById(int majorId);

    Major findByName(String majorNameInput);
}
