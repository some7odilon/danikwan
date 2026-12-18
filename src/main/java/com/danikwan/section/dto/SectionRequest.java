package com.danikwan.section.dto;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SectionRequest(
        @NotBlank @Size(max = 100) String intitule,
        @NotNull LocalDate dateCreation,
        @NotNull UUID responsableId,
        @NotNull UUID regionId,
        Boolean enExercice) {
}
