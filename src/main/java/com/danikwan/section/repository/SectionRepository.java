package com.danikwan.section.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.section.entity.Section;

public interface SectionRepository extends JpaRepository<Section, UUID> {
    boolean existsByIntituleIgnoreCase(String intitule);
}
