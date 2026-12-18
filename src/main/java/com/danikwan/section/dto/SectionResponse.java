package com.danikwan.section.dto;

import java.time.LocalDate;
import java.util.UUID;

public record SectionResponse(
        UUID id,
        String intitule,
        LocalDate dateCreation,
        UUID responsableId,
        UUID regionId,
        boolean enExercice) {
}
