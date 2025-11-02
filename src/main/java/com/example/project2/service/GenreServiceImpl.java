package com.example.project2.service;

import com.example.project2.model.Genre;
import com.example.project2.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class GenreServiceImpl implements GenreService {

    @Autowired
    private GenreRepository repository;

    @Override
    public Page<Genre> findAll(Pageable pageable) {
        return repository.findByIsDeletedFalse(pageable);
    }

    @Override
    public Optional<Genre> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Genre save(Genre genre) {
        return repository.save(genre);
    }

    @Override
    public void deletePhysically(Long id) {
        repository.deleteById(id);
    }

    @Override
    public void deleteLogically(Long id) {
        repository.findById(id).ifPresent(genre -> {
            genre.setDeleted(true);
            repository.save(genre);
        });
    }

    @Override
    public Page<Genre> search(String name, Pageable pageable) {
        return repository.searchByName(name, pageable);
    }

    @Override
    public List<Genre> findAllById(Set<Long> genreIds) {
        return repository.findAllById(genreIds);
    }
}