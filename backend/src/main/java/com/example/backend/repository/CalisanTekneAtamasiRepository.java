package com.example.backend.repository;

import com.example.backend.entity.CalisanTekneAtamasi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CalisanTekneAtamasiRepository extends JpaRepository<CalisanTekneAtamasi, Integer> {
}
