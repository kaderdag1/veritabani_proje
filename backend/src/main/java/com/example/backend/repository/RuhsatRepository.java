package com.example.backend.repository;

import com.example.backend.entity.Ruhsat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RuhsatRepository extends JpaRepository<Ruhsat, Integer> {
}
