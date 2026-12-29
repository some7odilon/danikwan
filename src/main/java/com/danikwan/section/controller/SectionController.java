package com.danikwan.section.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import com.danikwan.section.dto.SectionRequest;
import com.danikwan.section.dto.SectionResponse;
import com.danikwan.section.service.SectionService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;



@RestController
@RequestMapping("/api/sections")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class SectionController {

    private final SectionService sectionService;

    @GetMapping
    @PreAuthorize("hasAuthority('SECTION_LIRE')")
    public List<SectionResponse> lister() {
        return sectionService.lister();
    }


    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('SECTION_LIRE')")
    public SectionResponse trouverParId(@PathVariable UUID id) {
        return sectionService.trouverParId(id);
    }

    
    @PostMapping
    @PreAuthorize("hasAuthority('SECTION_CREER')")
    @ResponseStatus(HttpStatus.CREATED)
    public SectionResponse creer(@Valid @RequestBody SectionRequest sectionRequest) {
        return sectionService.creerSection(sectionRequest);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('SECTION_MODIFIER')")
    public SectionResponse modifier(@PathVariable UUID id, @Valid @RequestBody SectionRequest sectionRequest) {
        return sectionService.modifierSection(id, sectionRequest);
    }
   
    
}
