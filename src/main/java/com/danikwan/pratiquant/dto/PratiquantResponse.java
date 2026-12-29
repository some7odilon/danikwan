package com.danikwan.pratiquant.dto;

import java.time.LocalDate;
import java.util.UUID;

import com.danikwan.common.enums.MaturiteEnum;
import com.danikwan.common.enums.SexeEnum;
import com.danikwan.common.enums.StatutPratiquantEnum;

public record PratiquantResponse(
        UUID id,
        String code,
        String nom,
        String prenom,
        String lieuNaissance,
        LocalDate dateNaissance,
        String telephone,
        SexeEnum sexe,
        MaturiteEnum maturite,
        StatutPratiquantEnum statut,
        boolean avecHandicap,
        String observations,
        boolean abandon,
        LocalDate dateAbandon,
        boolean exclu,
        UUID clubId,
        String clubDenomination) {
}
