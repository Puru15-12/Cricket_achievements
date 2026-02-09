package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.cricket.commons.AuditableEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Date;


@Entity
@Table(name = "players")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Player extends AuditableEntity {

    @NotNull
    private String name;

    @NotNull
    private String fullName;

    private String nickname;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Country country;

    private String battingStyle;

    private String bowlingStyle;

    private String team;

    private LocalDate dateOfBirth;

    private String birthPlace;

    private Integer heightCm;

    private Integer jerseyNumber;

    private String imageUrl;

    private String countryFlag;

    @OneToOne (mappedBy = "player", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private PlayerBiodata biodata;
}
