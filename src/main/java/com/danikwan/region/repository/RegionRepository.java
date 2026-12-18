package com.danikwan.region.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.region.entity.Region;

public interface RegionRepository extends JpaRepository<Region, UUID> {
}
