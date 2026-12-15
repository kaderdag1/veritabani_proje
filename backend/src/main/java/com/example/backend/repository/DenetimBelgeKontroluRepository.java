package com.example.backend.repository;

import com.example.backend.entity.DenetimBelgeKontrolu;
import com.example.backend.entity.DenetimBelgeKontroluId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DenetimBelgeKontroluRepository extends JpaRepository<DenetimBelgeKontrolu, DenetimBelgeKontroluId> {
}
