package com.danikwan.pratiquant.entity;

import java.time.LocalDate;

import com.danikwan.club.entity.Club;
import com.danikwan.common.entity.BaseEntity;
import com.danikwan.common.enums.MaturiteEnum;
import com.danikwan.common.enums.SexeEnum;
import com.danikwan.common.enums.StatutPratiquantEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pratiquant")
public class Pratiquant extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String code;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String prenom;

    @Column(name = "\"lieuNaissance\"", length = 255)
    private String lieuNaissance;

    @Column(name = "\"dateNaissance\"", nullable = false)
    private LocalDate dateNaissance;

    @Column(nullable = false, length = 30)
    private String telephone;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private SexeEnum sexe;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MaturiteEnum maturite;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatutPratiquantEnum statut; 

    @Column(name = "\"avecHandicap\"", nullable = false)
    private boolean avecHandicap = false;

    @Column(length = 1000)
    private String observations;

    @Column(nullable = false)
    private boolean abandon = false;

    @Column(name = "\"dateAbandon\"")
    private LocalDate dateAbandon;

    @Column(nullable = false)
    private boolean exclu = false;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "club_id", nullable = true)
    private Club club;


}


