package com.danikwan.club.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.club.entity.ClubSuspension;

public interface ClubSuspensionRepository extends JpaRepository<ClubSuspension, UUID> {
    List<ClubSuspension> findByClubIdOrderByDateDebutDesc(UUID clubId);
    Optional<ClubSuspension> findFirstByClubIdAndLeveeFalseOrderByDateDebutDesc(UUID clubId);
}
