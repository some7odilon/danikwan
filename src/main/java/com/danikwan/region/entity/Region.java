package com.danikwan.region.entity;

import com.danikwan.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "region")
public class Region extends BaseEntity {

    @Column(nullable = false, unique = true)
    private Integer code;

    @Column(nullable = false)
    private String libelle;

    @Column(nullable = false)
    private String sigle;
    
}
