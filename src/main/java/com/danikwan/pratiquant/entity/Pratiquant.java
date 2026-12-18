package com.danikwan.pratiquant.entity;

import com.danikwan.common.entity.BaseEntity;

import jakarta.persistence.Entity;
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
}
