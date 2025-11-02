package com.example.project2.repository;

import com.example.project2.model.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для работы с сущностью "Жанр".
 */
@Repository
public interface GenreRepository extends JpaRepository<Genre, Long> {

    Page<Genre> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT g FROM Genre g WHERE g.isDeleted = false AND LOWER(g.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Genre> searchByName(@Param("name") String name, Pageable pageable);
}