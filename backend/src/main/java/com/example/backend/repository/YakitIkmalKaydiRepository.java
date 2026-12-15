package com.example.backend.repository;

import com.example.backend.entity.YakitIkmalKaydi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YakitIkmalKaydiRepository extends JpaRepository<YakitIkmalKaydi, Integer> {
}
