package com.example.backend.repository;

import com.example.backend.entity.BalikTuru;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BalikTuruRepository extends JpaRepository<BalikTuru, Integer> {
}
