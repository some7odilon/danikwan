package com.danikwan.section.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.danikwan.section.dto.SectionResponse;
import com.danikwan.section.dto.SectionRequest;
import com.danikwan.section.entity.Section;
import com.danikwan.section.repository.SectionRepository;
import com.danikwan.common.exception.ResourceNotFoundException;
import com.danikwan.common.exception.BusinessException;
import com.danikwan.pratiquant.entity.Pratiquant;
import com.danikwan.pratiquant.repository.PratiquantRepository;
import com.danikwan.region.entity.Region;
import com.danikwan.region.repository.RegionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class SectionService {

    private final SectionRepository sectionRepository;
    private final PratiquantRepository pratiquantRepository;
    private final RegionRepository regionRepository;

    @Transactional(readOnly = true)
    public List<SectionResponse> lister() {
        return sectionRepository.findAll().stream()
                .map(section -> new SectionResponse(
                        section.getId(),
                        section.getIntitule(),
                        section.getDateCreation(),
                        section.getResponsable() == null ? null : section.getResponsable().getId(),
                        section.getRegion() == null ? null : section.getRegion().getId(),
                        section.isEnExercice()))
                .toList();
    }

    @Transactional(readOnly = true)
    public SectionResponse trouverParId(UUID id) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section", id));

        return new SectionResponse(
                section.getId(),
                section.getIntitule(),
                section.getDateCreation(),
                section.getResponsable() == null ? null : section.getResponsable().getId(),
                section.getRegion() == null ? null : section.getRegion().getId(),
                section.isEnExercice());
    }



    @Transactional(readOnly = true)
    public SectionResponse trouverParIntitule(String intitule) {
        Section section = sectionRepository.findByIntituleIgnoreCase(intitule)
                .orElseThrow(() -> new ResourceNotFoundException("Section", intitule));

        return new SectionResponse(
                section.getId(),
                section.getIntitule(),
                section.getDateCreation(),
                section.getResponsable() == null ? null : section.getResponsable().getId(),
                section.getRegion() == null ? null : section.getRegion().getId(),
                section.isEnExercice());
    }

        

    public SectionResponse creerSection(SectionRequest request) {
        if (sectionRepository.existsByIntituleIgnoreCase(request.intitule())) {
            throw new BusinessException("Une section portant cet intitulé existe déjà");
        }

        Pratiquant responsable = request.responsableId() == null ? null : pratiquantRepository.findById(request.responsableId())
                .orElseThrow(() -> new ResourceNotFoundException("Pratiquant", request.responsableId()));
        Region region = request.regionId() == null ? null : regionRepository.findById(request.regionId())
                .orElseThrow(() -> new ResourceNotFoundException("Region", request.regionId()));

        Section section = new Section();
        section.setIntitule(request.intitule().trim());
        section.setDateCreation(request.dateCreation());
        section.setResponsable(responsable);
        section.setRegion(region);
        section.setEnExercice(request.enExercice() == null || request.enExercice());

        Section savedSection = sectionRepository.save(section);

        return new SectionResponse(
                savedSection.getId(),
                savedSection.getIntitule(),
                savedSection.getDateCreation(),
                savedSection.getResponsable() == null ? null : savedSection.getResponsable().getId(),
                savedSection.getRegion() == null ? null : savedSection.getRegion().getId(),
                savedSection.isEnExercice());
    }


    public SectionResponse modifierSection(UUID id, SectionRequest request) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Section", id));

        if (!section.getIntitule().equalsIgnoreCase(request.intitule()) &&
                sectionRepository.existsByIntituleIgnoreCase(request.intitule())) {
            throw new BusinessException("Une section portant cet intitulé existe déjà");
        }

        Pratiquant responsable = request.responsableId() == null ? section.getResponsable() : pratiquantRepository
                .findById(request.responsableId())
                .orElseThrow(() -> new ResourceNotFoundException("Pratiquant", request.responsableId()));
        Region region = request.regionId() == null ? section.getRegion() : regionRepository
                .findById(request.regionId())
                .orElseThrow(() -> new ResourceNotFoundException("Region", request.regionId()));

        section.setIntitule(request.intitule().trim());
        section.setDateCreation(request.dateCreation());
        section.setResponsable(responsable);
        section.setRegion(region);
        section.setEnExercice(request.enExercice() == null || request.enExercice());

        Section updatedSection = sectionRepository.save(section);

        return new SectionResponse(
                updatedSection.getId(),
                updatedSection.getIntitule(),
                updatedSection.getDateCreation(),
                updatedSection.getResponsable() == null ? null : updatedSection.getResponsable().getId(),
                updatedSection.getRegion() == null ? null : updatedSection.getRegion().getId(),
                updatedSection.isEnExercice());
    }



}
