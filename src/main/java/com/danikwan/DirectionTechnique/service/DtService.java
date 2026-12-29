package com.danikwan.DirectionTechnique.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.danikwan.DirectionTechnique.dto.DirectionTechniqueRequest;
import com.danikwan.DirectionTechnique.dto.DirectionTechniqueResponse;
import com.danikwan.DirectionTechnique.entity.DirectionTechnique;
import com.danikwan.DirectionTechnique.repository.DtRepository;
import com.danikwan.common.enums.TerritoireEnum;
import com.danikwan.common.exception.BusinessException;
import com.danikwan.common.exception.ResourceNotFoundException;
import com.danikwan.section.entity.Section;
import com.danikwan.section.repository.SectionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class DtService {

    private final DtRepository dtRepository;
    private final SectionRepository sectionRepository;

    @Transactional(readOnly = true)
    public List<DirectionTechniqueResponse> lister() {
        return dtRepository.findAll().stream()
                .map(this::versResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DirectionTechniqueResponse trouverParId(UUID id) {
        return versResponse(trouver(id));
    }

    public DirectionTechniqueResponse creer(DirectionTechniqueRequest request) {
        DirectionTechnique dt = new DirectionTechnique();
        appliquerRequest(dt, request);
        return versResponse(dtRepository.save(dt));
    }

    public DirectionTechniqueResponse modifier(UUID id, DirectionTechniqueRequest request) {
        DirectionTechnique dt = trouver(id);
        appliquerRequest(dt, request);
        return versResponse(dtRepository.save(dt));
    }

    private void appliquerRequest(DirectionTechnique dt, DirectionTechniqueRequest request) {
        Section section = null;
        if (request.territoire() == TerritoireEnum.NATIONALE) {
            if (request.sectionId() != null) {
                throw new BusinessException("Une Direction Technique nationale ne peut pas être rattachée à une section");
            }
        } else {
            if (request.sectionId() == null) {
                throw new BusinessException("Une Direction Technique territoriale doit être rattachée à une section");
            }
            section = sectionRepository.findById(request.sectionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Section", request.sectionId()));
            if (!section.isEnExercice()) {
                throw new BusinessException("Impossible de rattacher une Direction Technique à une section qui n'est pas en exercice");
            }
        }

        if (request.dateFinExercice() != null
                && request.dateFinExercice().isBefore(request.dateDebutExercice())) {
            throw new BusinessException("La date de fin doit être postérieure ou égale à la date de début");
        }

        dt.setTerritoire(request.territoire());
        dt.setTutelleSection(section);
        dt.setDt(request.dt().trim());
        dt.setDta(request.dta().trim());
        dt.setDateDebutExercice(request.dateDebutExercice());
        dt.setDateFinExercice(request.dateFinExercice());
        dt.setEnExercice(request.enExercice() == null || request.enExercice());
    }

    private DirectionTechnique trouver(UUID id) {
        return dtRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DirectionTechnique", id));
    }

    private DirectionTechniqueResponse versResponse(DirectionTechnique dt) {
        return new DirectionTechniqueResponse(
                dt.getId(),
                dt.getTerritoire(),
                dt.getTutelleSection() == null ? null : dt.getTutelleSection().getId(),
                dt.getTutelleSection() == null ? null : dt.getTutelleSection().getIntitule(),
                dt.getDt(),
                dt.getDta(),
                dt.getDateDebutExercice(),
                dt.getDateFinExercice(),
                dt.isEnExercice());
    }
}
