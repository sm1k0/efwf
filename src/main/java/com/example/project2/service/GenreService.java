package com.example.project2.service;

import com.example.project2.model.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface GenreService {
    Page<Genre> findAll(Pageable pageable);
    Optional<Genre> findById(Long id);
    Genre save(Genre genre);
    void deletePhysically(Long id);
    void deleteLogically(Long id);
    Page<Genre> search(String name, Pageable pageable);
    List<Genre> findAllById(Set<Long> genreIds);
}