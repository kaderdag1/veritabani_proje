package com.example.backend.repository;

import com.example.backend.entity.Tekne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TekneRepository extends JpaRepository<Tekne, Integer> {
}
