package com.example.project2.service;

import com.example.project2.model.Platform;
import com.example.project2.repository.PlatformRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class PlatformServiceImpl implements PlatformService {

    @Autowired
    private PlatformRepository repository;

    @Override
    public Page<Platform> findAll(Pageable pageable) {
        return repository.findByIsDeletedFalse(pageable);
    }

    @Override
    public Optional<Platform> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Platform save(Platform platform) {
        return repository.save(platform);
    }

    @Override
    public void deletePhysically(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteLogically(Long id) {
        repository.findById(id).ifPresent(platform -> {
            platform.setDeleted(true);
            repository.save(platform);
        });
    }

    @Override
    public Page<Platform> search(String name, Pageable pageable) {
        return repository.searchByName(name, pageable);
    }

    @Override
    public List<Platform> findAllById(Set<Long> platformIds) {
        return repository.findAllById(platformIds);
    }
}