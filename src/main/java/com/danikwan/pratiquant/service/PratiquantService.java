package com.danikwan.pratiquant.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.danikwan.club.entity.Club;
import com.danikwan.club.repository.ClubRepository;
import com.danikwan.common.exception.BusinessException;
import com.danikwan.common.exception.ResourceNotFoundException;
import com.danikwan.pratiquant.dto.PratiquantRequest;
import com.danikwan.pratiquant.dto.PratiquantResponse;
import com.danikwan.pratiquant.entity.Pratiquant;
import com.danikwan.pratiquant.repository.PratiquantRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PratiquantService {

    private final PratiquantRepository pratiquantRepository;
    private final ClubRepository clubRepository;

    @Transactional(readOnly = true)
    public List<PratiquantResponse> lister() {
        return pratiquantRepository.findAll().stream()
                .filter(pratiquant -> pratiquant.getClub().isEnExercice())
                .map(this::versResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public PratiquantResponse trouverParId(UUID id) {
        Pratiquant pratiquant = trouver(id);
        return versResponse(pratiquant);
    }

    @Transactional(readOnly = true)
    public PratiquantResponse trouverParNom(String nom) {

        Pratiquant pratiquant = pratiquantRepository.findByNomIgnoreCase(nom)
                .orElseThrow(() -> new ResourceNotFoundException("Pratiquant", nom));
        return versResponse(pratiquant);
    }   


    public PratiquantResponse creer(PratiquantRequest request) {
        Club club = trouverClub(request.clubId());
        verifierClubEligible(club);

        Pratiquant pratiquant = new Pratiquant();
        pratiquant.setCode(genererCodeUnique());
        appliquerRequest(pratiquant, request, club);

        return versResponse(pratiquantRepository.save(pratiquant));
    }

    public PratiquantResponse modifier(UUID id, PratiquantRequest request) {
        Pratiquant pratiquant = trouver(id);
        if (pratiquant.isExclu()) {
            throw new BusinessException("Un pratiquant exclu ne peut pas être modifié");
        }

        Club club = trouverClub(request.clubId());
        verifierClubEligible(club);
        appliquerRequest(pratiquant, request, club);
        return versResponse(pratiquantRepository.save(pratiquant));
    }

    public PratiquantResponse transferer(UUID id, UUID nouveauClubId) {
        Pratiquant pratiquant = trouver(id);
        if (pratiquant.isExclu()) {
            throw new BusinessException("Un pratiquant exclu ne peut pas être transféré");
        }
        if (pratiquant.isAbandon()) {
            throw new BusinessException("Un pratiquant ayant abandonné ne peut pas être transféré");
        }

        Club nouveauClub = trouverClub(nouveauClubId);
        verifierClubEligible(nouveauClub);
        pratiquant.setClub(nouveauClub);
        return versResponse(pratiquantRepository.save(pratiquant));
    }

    public PratiquantResponse signalerAbandon(UUID id) {
        Pratiquant pratiquant = trouver(id);
        if (pratiquant.isExclu()) {
            throw new BusinessException("Un pratiquant exclu ne peut pas être marqué en abandon");
        }
        pratiquant.setAbandon(true);
        pratiquant.setDateAbandon(LocalDate.now());
        return versResponse(pratiquantRepository.save(pratiquant));
    }

    public PratiquantResponse exclure(UUID id) {
        Pratiquant pratiquant = trouver(id);
        pratiquant.setExclu(true);
        pratiquant.setAbandon(false);
        pratiquant.setDateAbandon(null);
        return versResponse(pratiquantRepository.save(pratiquant));
    }

    private void appliquerRequest(Pratiquant pratiquant, PratiquantRequest request, Club club) {
        pratiquant.setNom(request.nom().trim());
        pratiquant.setPrenom(request.prenom().trim());
        pratiquant.setLieuNaissance(normaliserOptionnel(request.lieuNaissance()));
        pratiquant.setDateNaissance(request.dateNaissance());
        pratiquant.setTelephone(request.telephone().trim());
        pratiquant.setSexe(request.sexe());
        pratiquant.setMaturite(request.maturite());
        pratiquant.setStatut(request.statut());
        pratiquant.setAvecHandicap(request.avecHandicap() != null && request.avecHandicap());
        pratiquant.setObservations(normaliserOptionnel(request.observations()));
        pratiquant.setClub(club);
    }

    private String genererCodeUnique() {
        String code;
        do {
            code = "PRT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        } while (pratiquantRepository.existsByCodeIgnoreCase(code));
        return code;
    }

    private Pratiquant trouver(UUID id) {
        return pratiquantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pratiquant", id));
    }

    private Club trouverClub(UUID id) {
        return clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
    }

    private void verifierClubEligible(Club club) {
        if (!club.isEnExercice()) {
            throw new BusinessException("Impossible d'affecter un pratiquant à un club retiré");
        }
        if (club.isSuspendu()) {
            throw new BusinessException("Impossible d'affecter un pratiquant à un club suspendu");
        }
    }

    private String normaliserOptionnel(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private PratiquantResponse versResponse(Pratiquant pratiquant) {
        return new PratiquantResponse(
                pratiquant.getId(),
                pratiquant.getCode(),
                pratiquant.getNom(),
                pratiquant.getPrenom(),
                pratiquant.getLieuNaissance(),
                pratiquant.getDateNaissance(),
                pratiquant.getTelephone(),
                pratiquant.getSexe(),
                pratiquant.getMaturite(),
                pratiquant.getStatut(),
                pratiquant.isAvecHandicap(),
                pratiquant.getObservations(),
                pratiquant.isAbandon(),
                pratiquant.getDateAbandon(),
                pratiquant.isExclu(),
                pratiquant.getClub().getId(),
                pratiquant.getClub().getDenomination());
    }
}
