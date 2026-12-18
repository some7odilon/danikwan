package com.danikwan.section.entity;

import java.time.LocalDate;

import com.danikwan.common.entity.BaseEntity;
import com.danikwan.pratiquant.entity.Pratiquant;
import com.danikwan.region.entity.Region;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "section")
public class Section extends BaseEntity {

    @Column(nullable = false, unique = true, length = 100)
    private String intitule;

    @Column(nullable = false)
    private LocalDate dateCreation;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "responsable_id", nullable = false)
    private Pratiquant responsable;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "region_id", nullable = false)
    private Region region;

    @Column(nullable = false)
    private boolean enExercice = true;
}