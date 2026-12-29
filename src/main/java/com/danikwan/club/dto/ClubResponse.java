package com.danikwan.club.dto;

import java.time.LocalDate;
import java.util.UUID;

public record ClubResponse(
        UUID sectionId,
        String sectionIntitule,
        UUID id,
        String denomination,
        String sigle,
        String lieu,
        LocalDate dateOuverture,
        String codeMS,
        String nomCompletMS,
        String gradeMS,
        String telephoneMS,
        String emailMS,
        String nomCompletPresident,
        String telephonePresident,
        String emailPresident,
        boolean enExercice,
        boolean suspendu,
        LocalDate dateRetrait) {
}
