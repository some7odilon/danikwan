package com.danikwan.club.dto;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ClubRequest(
        UUID sectionId,
        @NotBlank @Size(max = 100) String denomination,
        @Size(max = 100) String sigle,
        @NotBlank @Size(max = 255) String lieu,
        LocalDate dateOuverture,
        @Size(max = 100) String codeMS,
        @Size(max = 255) String nomCompletMS,
        @Size(max = 100) String gradeMS,
        @NotBlank @Size(max = 30) String telephoneMS,
        @Email @Size(max = 255) String emailMS,
        @NotBlank @Size(max = 255) String nomCompletPresident,
        @Size(max = 30) String telephonePresident,
        @Email @Size(max = 255) String emailPresident) {
}
