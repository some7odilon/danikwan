package com.danikwan.club.dto;

import java.time.LocalDate;
import java.util.UUID;

public record SuspensionResponse(
        UUID id,
        UUID clubId,
        String motif,
        LocalDate dateDebut,
        LocalDate dateFin,
        boolean levee,
        LocalDate dateLevee) {
}
