package com.danikwan.pratiquant.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.pratiquant.entity.Pratiquant;

public interface PratiquantRepository extends JpaRepository<Pratiquant, UUID> {
}
