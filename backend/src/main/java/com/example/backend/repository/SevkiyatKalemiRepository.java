package com.example.backend.repository;

import com.example.backend.entity.SevkiyatKalemi;
import com.example.backend.entity.SevkiyatKalemiId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SevkiyatKalemiRepository extends JpaRepository<SevkiyatKalemi, SevkiyatKalemiId> {
}
