package com.danikwan.club.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.danikwan.club.entity.Club;
import java.util.Optional;

public interface ClubRepository extends JpaRepository<Club, UUID> {
    boolean existsByDenominationIgnoreCase(String denomination);
    boolean existsBySigleIgnoreCase(String sigle);
    Optional<Club> findByDenominationIgnoreCase(String denomination);
    Optional<Club> findBySigleIgnoreCase(String sigle);
}
