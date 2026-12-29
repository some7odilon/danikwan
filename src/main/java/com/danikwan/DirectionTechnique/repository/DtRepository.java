package com.danikwan.DirectionTechnique.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.DirectionTechnique.entity.DirectionTechnique;

public interface DtRepository extends JpaRepository<DirectionTechnique, UUID> {
}
