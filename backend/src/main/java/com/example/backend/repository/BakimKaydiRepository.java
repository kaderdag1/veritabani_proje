package com.example.backend.repository;

import com.example.backend.entity.BakimKaydi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BakimKaydiRepository extends JpaRepository<BakimKaydi, Integer> {
}
