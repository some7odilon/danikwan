package com.danikwan.club.entity;

import java.time.LocalDate;

import com.danikwan.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.danikwan.section.entity.Section;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;


@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "club")
public class Club extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String denomination;

    @Column(unique = true, length = 100)
    private String sigle;

    @Column(nullable = false)
    private String lieu;

    @Column(name = "\"dateOuverture\"")
    private LocalDate dateOuverture;

    @Column(name = "\"codeMS\"", length = 100)
    private String codeMS;

    @Column(name = "\"nomCompletMS\"", length = 255)
    private String nomCompletMS;

    @Column(name = "\"gradeMS\"", length = 100)
    private String gradeMS;

    @Column(name = "\"telephoneMS\"", nullable = false, length = 30)
    private String telephoneMS;

    @Column(name = "\"emailMS\"", length = 255)
    private String emailMS;

    @Column(name = "\"nomCompletPresident\"", nullable = false, length = 255)
    private String nomCompletPresident;

    @Column(name = "\"telephonePresident\"", length = 30)
    private String telephonePresident;

    @Column(name = "\"emailPresident\"", length = 255)
    private String emailPresident;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = true)
    private Section section;

    @Column(name = "\"enExercice\"", nullable = false)
    private boolean enExercice = true;

    @Column(nullable = false)
    private boolean suspendu = false;

    @Column(name = "\"dateRetrait\"")
    private LocalDate dateRetrait;
    

}
