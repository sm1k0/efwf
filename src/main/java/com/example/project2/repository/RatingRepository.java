package com.example.project2.repository;

import com.example.project2.model.Rating;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Репозиторий для работы с сущностью "Рейтинг".
 */
@Repository
public interface RatingRepository extends JpaRepository<Rating, Long> {

    Page<Rating> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT r FROM Rating r WHERE r.isDeleted = false AND LOWER(r.code) LIKE LOWER(CONCAT('%', :code, '%'))")
    Page<Rating> searchByCode(@Param("code") String code, Pageable pageable);
}