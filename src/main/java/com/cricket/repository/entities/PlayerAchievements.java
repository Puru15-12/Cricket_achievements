package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.cricket.commons.AuditableEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;

@Builder
@Entity
@Getter
@Setter
@Table(name = "player_achievements")
@AllArgsConstructor
@NoArgsConstructor
public class PlayerAchievements extends AuditableEntity {

    @NotNull
    private String title;

    @NotNull
    private String year;

    private String description;
}
