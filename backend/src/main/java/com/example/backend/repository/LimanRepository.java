package com.example.backend.repository;

import com.example.backend.entity.Liman;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LimanRepository extends JpaRepository<Liman, Integer> {
}
