package com.danikwan.DirectionTechnique.entity;

import java.time.LocalDate;

import com.danikwan.common.entity.BaseEntity;
import com.danikwan.common.enums.TerritoireEnum;
import com.danikwan.section.entity.Section;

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
@Table(name = "direction_technique")
public class DirectionTechnique extends BaseEntity {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TerritoireEnum territoire;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id")
    private Section tutelleSection;

    @Column(nullable = false)
    private String dt;


    @Column(nullable = false)
    private String dta;


    private LocalDate dateDebutExercice;

    private LocalDate dateFinExercice;

    private boolean enExercice = true;
}
