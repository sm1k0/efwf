package com.example.project2.service;

import com.example.project2.model.Developer;
import com.example.project2.repository.DeveloperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    @Autowired
    private DeveloperRepository repository;

    @Override
    public Page<Developer> findAll(Pageable pageable) {
        return repository.findByIsDeletedFalse(pageable);
    }

    @Override
    public Optional<Developer> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Developer save(Developer developer) {
        return repository.save(developer);
    }

    @Override
    public void deletePhysically(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteLogically(Long id) {
        repository.findById(id).ifPresent(dev -> {
            dev.setDeleted(true);
            repository.save(dev);
        });
    }

    @Override
    public Page<Developer> search(String name, Pageable pageable) {
        return repository.searchByName(name, pageable);
    }
}