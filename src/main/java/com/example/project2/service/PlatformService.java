package com.example.project2.service;

import com.example.project2.model.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface PlatformService {
    Page<Platform> findAll(Pageable pageable);
    Optional<Platform> findById(Long id);
    Platform save(Platform platform);
    void deletePhysically(Long id);
    void deleteLogically(Long id);
    Page<Platform> search(String name, Pageable pageable);
    List<Platform> findAllById(Set<Long> platformIds);
}