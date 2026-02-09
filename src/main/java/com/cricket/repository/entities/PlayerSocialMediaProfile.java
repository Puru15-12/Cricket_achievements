package com.cricket.repository.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import com.cricket.commons.AuditableEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Builder
@Entity
@Getter
@Setter
@Table(name = "player_social_media")
@AllArgsConstructor
@NoArgsConstructor
public class PlayerSocialMediaProfile extends AuditableEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "player_id", nullable = false, referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_player_social_media_profile_player_id"))
    private Player player;

    private SocialMediaPlatform platform;

    private String url;

    private String username;

    private Long followers;

}
