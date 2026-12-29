package com.danikwan.club.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record SuspensionRequest(
        @NotBlank @Size(max = 1000) String motif,
        @NotNull LocalDate dateDebut,
        @NotNull LocalDate dateFin) {
}
