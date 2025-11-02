package com.example.project2.repository;

import com.example.project2.model.Platform;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PlatformRepository extends JpaRepository<Platform, Long> {

    Page<Platform> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT p FROM Platform p WHERE p.isDeleted = false AND LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Platform> searchByName(@Param("name") String name, Pageable pageable);
}