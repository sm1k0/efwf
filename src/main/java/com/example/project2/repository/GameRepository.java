package com.example.project2.repository;

import com.example.project2.model.Game;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface GameRepository extends JpaRepository<Game, Long> {

    Page<Game> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT g FROM Game g WHERE g.isDeleted = false AND LOWER(g.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    Page<Game> searchByTitle(@Param("title") String title, Pageable pageable);

    @Query("SELECT g FROM Game g WHERE g.isDeleted = false " +
            "AND (:genreId IS NULL OR :genreId IN (SELECT gen.id FROM g.genres gen)) " +
            "AND (:developerId IS NULL OR g.developer.id = :developerId) " +
            "AND LOWER(g.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    Page<Game> searchByTitleAndFilters(@Param("title") String title,
                                       @Param("genreId") Long genreId,
                                       @Param("developerId") Long developerId,
                                       Pageable pageable);
}