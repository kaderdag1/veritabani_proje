package com.example.backend.repository;

import com.example.backend.entity.Belge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BelgeRepository extends JpaRepository<Belge, Integer> {
}
