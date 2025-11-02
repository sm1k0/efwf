package com.example.project2.service;

import com.example.project2.model.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface GameService {
    Page<Game> findAll(Pageable pageable);
    Page<Game> search(String title, Pageable pageable);
    Page<Game> searchWithFilters(String title, Long genreId, Long developerId, Pageable pageable);
    Optional<Game> findById(Long id);
    void save(Game game);
    void deletePhysically(Long id);
    void deleteLogically(Long id);
}