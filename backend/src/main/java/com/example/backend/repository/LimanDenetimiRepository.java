package com.example.backend.repository;

import com.example.backend.entity.LimanDenetimi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LimanDenetimiRepository extends JpaRepository<LimanDenetimi, Integer> {
}
