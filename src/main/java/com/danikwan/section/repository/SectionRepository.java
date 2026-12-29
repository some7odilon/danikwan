package com.danikwan.section.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.section.entity.Section;

import java.util.Optional;

public interface SectionRepository extends JpaRepository<Section, UUID> {
    boolean existsByIntituleIgnoreCase(String intitule);
    Optional<Section> findByIntituleIgnoreCase(String intitule);

    boolean existsByResponsableId(UUID responsableId);
    Optional<Section> findByResponsableId(UUID responsableId);

}
