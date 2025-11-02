package com.example.project2.service;

import com.example.project2.model.Game;
import com.example.project2.repository.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class GameServiceImpl implements GameService {

    @Autowired
    private GameRepository repository;

    @Override
    public Page<Game> findAll(Pageable pageable) {
        return repository.findByIsDeletedFalse(pageable);
    }

    @Override
    public Page<Game> search(String title, Pageable pageable) {
        return repository.searchByTitle(title, pageable);
    }

    @Override
    public Page<Game> searchWithFilters(String title, Long genreId, Long developerId, Pageable pageable) {
        return repository.searchByTitleAndFilters(title, genreId, developerId, pageable);
    }

    @Override
    public Optional<Game> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public void save(Game game) {
        repository.save(game);
    }

    @Override
    public void deletePhysically(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteLogically(Long id) {
        repository.findById(id).ifPresent(game -> {
            game.setDeleted(true);
            repository.save(game);
        });
    }
}