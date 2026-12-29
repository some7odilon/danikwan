package com.danikwan.pratiquant.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.danikwan.pratiquant.dto.PratiquantRequest;
import com.danikwan.pratiquant.dto.PratiquantResponse;
import com.danikwan.pratiquant.service.PratiquantService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/pratiquants")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PratiquantController {

    private final PratiquantService pratiquantService;

    @GetMapping
    @PreAuthorize("hasAuthority('PRATIQUANT_LIRE')")
    public List<PratiquantResponse> lister() {
        return pratiquantService.lister();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('PRATIQUANT_LIRE')")
    public PratiquantResponse trouverParId(@PathVariable UUID id) {
        return pratiquantService.trouverParId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('PRATIQUANT_CREER')")
    @ResponseStatus(HttpStatus.CREATED)
    public PratiquantResponse creer(@Valid @RequestBody PratiquantRequest request) {
        return pratiquantService.creer(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('PRATIQUANT_MODIFIER')")
    public PratiquantResponse modifier(@PathVariable UUID id,
                                       @Valid @RequestBody PratiquantRequest request) {
        return pratiquantService.modifier(id, request);
    }

    @PatchMapping("/{id}/transferer")
    @PreAuthorize("hasAuthority('PRATIQUANT_TRANSFERER')")
    public PratiquantResponse transferer(@PathVariable UUID id,
                                         @RequestBody @Valid TransfertRequest request) {
        return pratiquantService.transferer(id, request.nouveauClubId());
    }

    @PatchMapping("/{id}/abandon")
    @PreAuthorize("hasAuthority('PRATIQUANT_ABANDONNER')")
    public PratiquantResponse abandonner(@PathVariable UUID id) {
        return pratiquantService.signalerAbandon(id);
    }

    @PatchMapping("/{id}/exclure")
    @PreAuthorize("hasAuthority('PRATIQUANT_EXCLURE')")
    public PratiquantResponse exclure(@PathVariable UUID id) {
        return pratiquantService.exclure(id);
    }

    public record TransfertRequest(@NotNull UUID nouveauClubId) {
    }
}
