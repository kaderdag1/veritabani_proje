package com.example.backend.repository;

import com.example.backend.entity.Sefer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeferRepository extends JpaRepository<Sefer, Integer> {
}
