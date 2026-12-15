package com.example.backend.repository;

import com.example.backend.entity.BelgeTuru;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BelgeTuruRepository extends JpaRepository<BelgeTuru, Integer> {
}
