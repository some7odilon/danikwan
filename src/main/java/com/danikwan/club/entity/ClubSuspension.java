package com.danikwan.club.entity;

import java.time.LocalDate;

import com.danikwan.common.entity.BaseEntity;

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
@Table(name = "club_suspension")
public class ClubSuspension extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "club_id", nullable = false)
    private Club club;

    @Column(nullable = false, length = 1000)
    private String motif;

    @Column(name = "\"dateDebut\"", nullable = false)
    private LocalDate dateDebut;

    @Column(name = "\"dateFin\"", nullable = false)
    private LocalDate dateFin;

    @Column(nullable = false)
    private boolean levee = false;

    @Column(name = "\"dateLevee\"")
    private LocalDate dateLevee;
}
