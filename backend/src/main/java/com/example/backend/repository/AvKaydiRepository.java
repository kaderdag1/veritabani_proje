package com.example.backend.repository;

import com.example.backend.entity.AvKaydi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AvKaydiRepository extends JpaRepository<AvKaydi, Integer> {
}
