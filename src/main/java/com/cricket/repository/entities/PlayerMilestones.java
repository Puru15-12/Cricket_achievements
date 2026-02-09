package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.cricket.commons.AuditableEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Builder
@Entity
@Getter
@Setter
@Table(name = "player_milestones")
@AllArgsConstructor
@NoArgsConstructor
public class PlayerMilestones extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_player_achievements_player_id"))
    private Player player;

    @NotNull
    private String title;

    @NotNull
    private String year;

    @Column(columnDefinition = "TEXT")
    private String description;
}
