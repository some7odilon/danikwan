package com.danikwan.club.service;

import java.util.List;
import java.util.UUID;
import java.time.LocalDate;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.danikwan.club.dto.ClubRequest;
import com.danikwan.club.dto.ClubResponse;
import com.danikwan.club.entity.Club;
import com.danikwan.club.repository.ClubRepository;
import com.danikwan.common.exception.BusinessException;
import com.danikwan.common.exception.ResourceNotFoundException;
import com.danikwan.section.entity.Section;
import com.danikwan.section.repository.SectionRepository;
import com.danikwan.club.entity.ClubSuspension;
import com.danikwan.club.repository.ClubSuspensionRepository;
import com.danikwan.club.dto.SuspensionResponse;
import com.danikwan.club.dto.SuspensionRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ClubService {


    private final ClubRepository clubRepository;
    private final SectionRepository sectionRepository;
    private final ClubSuspensionRepository clubSuspensionRepository;

    @Transactional(readOnly = true)
    public List<ClubResponse> lister() {
        return clubRepository.findAll().stream()
                .filter(Club::isEnExercice)
                .map(this::versResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ClubResponse trouverParId(UUID id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
        return versResponse(club);
    }

    @Transactional(readOnly = true)
    public ClubResponse trouverParDenomination(String denomination) {
        Club club = clubRepository.findByDenominationIgnoreCase(denomination)
                .orElseThrow(() -> new ResourceNotFoundException("Club", denomination));
        return versResponse(club);
    }
    

    public ClubResponse creerClub(ClubRequest request) {
        String denomination = request.denomination().trim();
        String sigle = normaliserOptionnel(request.sigle());

        if (clubRepository.existsByDenominationIgnoreCase(denomination)) {
            throw new BusinessException("Un club portant cette dénomination existe déjà");
        }
        if (sigle != null && clubRepository.existsBySigleIgnoreCase(sigle)) {
            throw new BusinessException("Un club portant ce sigle existe déjà");
        }

        Club club = new Club();
        appliquerRequest(club, request, denomination, sigle);
        Club savedClub = clubRepository.save(club);
        return versResponse(savedClub);
    }

    public ClubResponse modifierClub(UUID id, ClubRequest request) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));

        String denomination = request.denomination().trim();
        String sigle = normaliserOptionnel(request.sigle());

        if (!club.getDenomination().equalsIgnoreCase(denomination)
                && clubRepository.existsByDenominationIgnoreCase(denomination)) {
            throw new BusinessException("Un club portant cette dénomination existe déjà");
        }
        if (sigle != null
                && (club.getSigle() == null || !club.getSigle().equalsIgnoreCase(sigle))
                && clubRepository.existsBySigleIgnoreCase(sigle)) {
            throw new BusinessException("Un club portant ce sigle existe déjà");
        }

        appliquerRequest(club, request, denomination, sigle);
        return versResponse(clubRepository.save(club));
    }

    public void supprimerClub(UUID id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
        if (!club.isEnExercice()) {
            throw new BusinessException("Ce club a déjà été retiré.");
        }
        club.setEnExercice(false);
        club.setSuspendu(false);
        club.setDateRetrait(LocalDate.now());
        clubRepository.save(club);
    }

    public ClubResponse suspendre(UUID id, SuspensionRequest request) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
        if (!club.isEnExercice()) {
            throw new BusinessException("Impossible de suspendre un club retiré");
        }
        if (club.isSuspendu()) {
            throw new BusinessException("Ce club est déjà suspendu");
        }
        if (request.dateFin().isBefore(request.dateDebut())) {
            throw new BusinessException("La date de fin doit être postérieure ou égale à la date de début");
        }

        ClubSuspension suspension = new ClubSuspension();
        suspension.setClub(club);
        suspension.setMotif(request.motif().trim());
        suspension.setDateDebut(request.dateDebut());
        suspension.setDateFin(request.dateFin());
        clubSuspensionRepository.save(suspension);
        club.setSuspendu(true);
        return versResponse(clubRepository.save(club));
    }

    public ClubResponse leverSuspension(UUID id) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
        if (!club.isEnExercice()) {
            throw new BusinessException("Impossible de lever une suspension sur un club retiré");
        }
        if (!club.isSuspendu()) {
            throw new BusinessException("Ce club n'est pas suspendu");
        }

        clubSuspensionRepository.findFirstByClubIdAndLeveeFalseOrderByDateDebutDesc(id)
                .ifPresent(suspension -> {
                    suspension.setLevee(true);
                    suspension.setDateLevee(LocalDate.now());
                    clubSuspensionRepository.save(suspension);
                });
        club.setSuspendu(false);
        return versResponse(clubRepository.save(club));
    }

    public List<SuspensionResponse> listerSuspensions(UUID id) {
        clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));
        return clubSuspensionRepository.findByClubIdOrderByDateDebutDesc(id).stream()
                .map(suspension -> new SuspensionResponse(
                        suspension.getId(),
                        suspension.getClub().getId(),
                        suspension.getMotif(),
                        suspension.getDateDebut(),
                        suspension.getDateFin(),
                        suspension.isLevee(),
                        suspension.getDateLevee()))
                .toList();
    }

    
    public ClubResponse affecterSection(UUID id, UUID sectionId) {
        Club club = clubRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Club", id));

        if (sectionId == null) {
            club.setSection(null);
            return versResponse(clubRepository.save(club));
        }

        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new ResourceNotFoundException("Section", sectionId));
        if (!section.isEnExercice()) {
            throw new BusinessException("Impossible d'affecter un club à une section qui n'est pas en exercice");
        }

        club.setSection(section);
        return versResponse(clubRepository.save(club));
    }

    private void appliquerRequest(Club club, ClubRequest request,
                                  String denomination, String sigle) {
        Section section = null;
        if (request.sectionId() != null) {
            section = sectionRepository.findById(request.sectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Section", request.sectionId()));
            if (!section.isEnExercice()) {
                throw new BusinessException("Impossible d'affecter un club à une section qui n'est pas en exercice");
            }
        }

        club.setDenomination(denomination);
        club.setSigle(sigle);
        club.setLieu(request.lieu().trim());
        club.setDateOuverture(request.dateOuverture());
        club.setCodeMS(normaliserOptionnel(request.codeMS()));
        club.setNomCompletMS(normaliserOptionnel(request.nomCompletMS()));
        club.setGradeMS(normaliserOptionnel(request.gradeMS()));
        club.setTelephoneMS(request.telephoneMS().trim());
        club.setEmailMS(normaliserOptionnel(request.emailMS()));
        club.setNomCompletPresident(request.nomCompletPresident().trim());
        club.setTelephonePresident(normaliserOptionnel(request.telephonePresident()));
        club.setEmailPresident(normaliserOptionnel(request.emailPresident()));
        club.setSection(section);
    }

    private String normaliserOptionnel(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private ClubResponse versResponse(Club club) {
        return new ClubResponse(
                club.getSection() == null ? null : club.getSection().getId(),
                club.getSection() == null ? null : club.getSection().getIntitule(),
                club.getId(),
                club.getDenomination(),
                club.getSigle(),
                club.getLieu(),
                club.getDateOuverture(),
                club.getCodeMS(),
                club.getNomCompletMS(),
                club.getGradeMS(),
                club.getTelephoneMS(),
                club.getEmailMS(),
                club.getNomCompletPresident(),
                club.getTelephonePresident(),
                club.getEmailPresident(),
                club.isEnExercice(),
                club.isSuspendu(),
                club.getDateRetrait());
    }
}
