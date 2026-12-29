package com.danikwan.pratiquant.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.danikwan.common.enums.MaturiteEnum;
import com.danikwan.common.enums.SexeEnum;
import com.danikwan.common.enums.StatutPratiquantEnum;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

public record PratiquantRequest(
        @NotBlank @Size(max = 100) String nom,
        @NotBlank @Size(max = 100) String prenom,
        @Size(max = 255) String lieuNaissance,
        @NotNull @Past LocalDate dateNaissance,
        @NotBlank @Size(max = 30) String telephone,
        @NotNull SexeEnum sexe,
        @NotNull MaturiteEnum maturite,
        @NotNull StatutPratiquantEnum statut,
        Boolean avecHandicap,
        @Size(max = 1000) String observations,
        @NotNull UUID clubId) {
}
