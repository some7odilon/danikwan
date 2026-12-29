package com.danikwan.club.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.danikwan.club.dto.ClubRequest;
import com.danikwan.club.dto.ClubResponse;
import com.danikwan.club.service.ClubService;
import com.danikwan.club.dto.SuspensionRequest;
import com.danikwan.club.dto.SuspensionResponse;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/clubs")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class ClubController {

    private final ClubService clubService;

    @GetMapping
    @PreAuthorize("hasAuthority('CLUB_LIRE')")
    public List<ClubResponse> lister() {
        return clubService.lister();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('CLUB_LIRE')")
    public ClubResponse trouverParId(@PathVariable UUID id) {
        return clubService.trouverParId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('CLUB_CREER')")
    @ResponseStatus(HttpStatus.CREATED)
    public ClubResponse creer(@Valid @RequestBody ClubRequest request) {
        return clubService.creerClub(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('CLUB_MODIFIER')")
    public ClubResponse modifier(@PathVariable UUID id,
                                 @Valid @RequestBody ClubRequest request) {
        return clubService.modifierClub(id, request);
    }

    @PatchMapping("/{id}/section")
    @PreAuthorize("hasAuthority('CLUB_MODIFIER')")
    public ClubResponse affecterSection(@PathVariable UUID id,
                                        @RequestBody @Valid AffectationSectionRequest request) {
        return clubService.affecterSection(id, request.sectionId());
    }

    @PatchMapping("/{id}/suspendre")
    @PreAuthorize("hasAuthority('CLUB_MODIFIER')")
    public ClubResponse suspendre(@PathVariable UUID id,
                                  @RequestBody @Valid SuspensionRequest request) {
        return clubService.suspendre(id, request);
    }

    @PatchMapping("/{id}/suspension/lever")
    @PreAuthorize("hasAuthority('CLUB_MODIFIER')")
    public ClubResponse leverSuspension(@PathVariable UUID id) {
        return clubService.leverSuspension(id);
    }

    @GetMapping("/{id}/suspensions")
    @PreAuthorize("hasAuthority('CLUB_LIRE')")
    public List<SuspensionResponse> listerSuspensions(@PathVariable UUID id) {
        return clubService.listerSuspensions(id);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('CLUB_SUPPRIMER')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void supprimer(@PathVariable UUID id) {
        clubService.supprimerClub(id);
    }

    public record AffectationSectionRequest(UUID sectionId) {
    }
}
