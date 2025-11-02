package com.example.project2.service;

import com.example.project2.model.Rating;
import com.example.project2.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RatingServiceImpl implements RatingService {

    @Autowired
    private RatingRepository repository;

    @Override
    public Page<Rating> findAll(Pageable pageable) {
        return repository.findByIsDeletedFalse(pageable);
    }

    @Override
    public Optional<Rating> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Rating save(Rating rating) {
        return repository.save(rating);
    }

    @Override
    public void deletePhysically(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteLogically(Long id) {
        repository.findById(id).ifPresent(rating -> {
            rating.setDeleted(true);
            repository.save(rating);
        });
    }

    @Override
    public Page<Rating> search(String code, Pageable pageable) {
        return repository.searchByCode(code, pageable);
    }
}