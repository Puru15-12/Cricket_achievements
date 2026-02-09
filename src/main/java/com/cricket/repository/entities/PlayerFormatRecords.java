package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import com.cricket.commons.AuditableEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Builder
@Entity
@Getter
@Setter
@Table(name = "player_format_stats")
@AllArgsConstructor
@NoArgsConstructor
public class PlayerFormatRecords extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_player_achievements_player_id"))
    private Player player;

    @Enumerated(EnumType.STRING)
    private FormatType format;

    private Integer matches;

    private Integer innings;

    private Integer runs;

    @Column(name = "highest_score")
    private String highestScore;

    private Double average;

    @Column(name = "strike_rate")
    private Double strikeRate;

    private Integer hundreds;

    private Integer fifties;

    private Integer wickets;

    @Column(name = "best_bowling")
    private String bestBowling;

     //-- Debut info

    @Column(name = "debut_date")
    private LocalDate debutDate;

    @Column(name = "debut_against")
    private String debutAgainst;

    @Column(name = "debut_venue")
    private String debutVenue;
}
