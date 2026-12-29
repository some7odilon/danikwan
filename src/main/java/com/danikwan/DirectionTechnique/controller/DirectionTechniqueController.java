package com.danikwan.DirectionTechnique.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.danikwan.DirectionTechnique.dto.DirectionTechniqueRequest;
import com.danikwan.DirectionTechnique.dto.DirectionTechniqueResponse;
import com.danikwan.DirectionTechnique.service.DtService;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/directions-techniques")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class DirectionTechniqueController {

    private final DtService dtService;

    @GetMapping
    @PreAuthorize("hasAuthority('DT_LIRE')")
    public List<DirectionTechniqueResponse> lister() {
        return dtService.lister();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('DT_LIRE')")
    public DirectionTechniqueResponse trouverParId(@PathVariable UUID id) {
        return dtService.trouverParId(id);
    }

    @PostMapping
    @PreAuthorize("hasAuthority('DT_CREER')")
    @ResponseStatus(HttpStatus.CREATED)
    public DirectionTechniqueResponse creer(@Valid @RequestBody DirectionTechniqueRequest request) {
        return dtService.creer(request);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('DT_MODIFIER')")
    public DirectionTechniqueResponse modifier(@PathVariable UUID id,
                                               @Valid @RequestBody DirectionTechniqueRequest request) {
        return dtService.modifier(id, request);
    }

    
}
