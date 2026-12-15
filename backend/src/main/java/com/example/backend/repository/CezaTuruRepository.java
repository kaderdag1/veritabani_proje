package com.example.backend.repository;

import com.example.backend.entity.CezaTuru;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CezaTuruRepository extends JpaRepository<CezaTuru, Integer> {
}
