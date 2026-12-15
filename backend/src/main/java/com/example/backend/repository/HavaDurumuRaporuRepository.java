package com.example.backend.repository;

import com.example.backend.entity.HavaDurumuRaporu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HavaDurumuRaporuRepository extends JpaRepository<HavaDurumuRaporu, Integer> {
}
