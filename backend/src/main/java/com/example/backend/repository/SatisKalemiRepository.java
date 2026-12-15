package com.example.backend.repository;

import com.example.backend.entity.SatisKalemi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SatisKalemiRepository extends JpaRepository<SatisKalemi, Integer> {
}
