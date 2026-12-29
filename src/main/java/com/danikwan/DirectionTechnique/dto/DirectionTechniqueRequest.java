package com.danikwan.DirectionTechnique.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.danikwan.common.enums.TerritoireEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record DirectionTechniqueRequest(
        @NotNull TerritoireEnum territoire,
        UUID sectionId,
        @NotBlank @Size(max = 255) String dt,
        @NotBlank @Size(max = 255) String dta,
        @NotNull LocalDate dateDebutExercice,
        LocalDate dateFinExercice,
        Boolean enExercice) {
}
