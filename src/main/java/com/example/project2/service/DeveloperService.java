package com.example.project2.service;

import com.example.project2.model.Developer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface DeveloperService {
    Page<Developer> findAll(Pageable pageable);
    Optional<Developer> findById(Long id);
    Developer save(Developer developer);
    void deletePhysically(Long id);
    void deleteLogically(Long id);
    Page<Developer> search(String name, Pageable pageable);
}