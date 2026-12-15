package com.example.backend.repository;

import com.example.backend.entity.TekneSahibi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TekneSahibiRepository extends JpaRepository<TekneSahibi, Integer> {
}
