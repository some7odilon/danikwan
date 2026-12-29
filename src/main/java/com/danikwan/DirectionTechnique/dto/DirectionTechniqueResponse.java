package com.danikwan.DirectionTechnique.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.danikwan.common.enums.TerritoireEnum;

public record DirectionTechniqueResponse(
        UUID id,
        TerritoireEnum territoire,
        UUID sectionId,
        String sectionIntitule,
        String dt,
        String dta,
        LocalDate dateDebutExercice,
        LocalDate dateFinExercice,
        boolean enExercice) {
}
