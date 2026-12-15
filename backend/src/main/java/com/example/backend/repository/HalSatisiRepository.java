package com.example.backend.repository;

import com.example.backend.entity.HalSatisi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HalSatisiRepository extends JpaRepository<HalSatisi, Integer> {
}
