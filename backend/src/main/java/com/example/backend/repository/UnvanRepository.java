package com.example.backend.repository;

import com.example.backend.entity.Unvan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UnvanRepository extends JpaRepository<Unvan, Integer> {
}
