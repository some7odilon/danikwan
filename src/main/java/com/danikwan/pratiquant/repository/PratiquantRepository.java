package com.danikwan.pratiquant.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.pratiquant.entity.Pratiquant;

import java.util.Optional;


public interface PratiquantRepository extends JpaRepository<Pratiquant, UUID> {
    boolean existsByCodeIgnoreCase(String code);
    Optional<Pratiquant> findByCodeIgnoreCase(String code);
    boolean existsByNomIgnoreCase(String nom);
    Optional<Pratiquant> findByNomIgnoreCase(String nom);
}
