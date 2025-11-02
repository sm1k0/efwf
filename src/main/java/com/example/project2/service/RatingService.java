package com.example.project2.service;

import com.example.project2.model.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface RatingService {
    Page<Rating> findAll(Pageable pageable);
    Optional<Rating> findById(Long id);
    Rating save(Rating rating);
    void deletePhysically(Long id);
    void deleteLogically(Long id);
    Page<Rating> search(String code, Pageable pageable);
}