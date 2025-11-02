package com.example.project2.repository;

import com.example.project2.model.Developer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DeveloperRepository extends JpaRepository<Developer, Long> {

    Page<Developer> findByIsDeletedFalse(Pageable pageable);

    @Query("SELECT d FROM Developer d WHERE d.isDeleted = false AND LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    Page<Developer> searchByName(@Param("name") String name, Pageable pageable);
}