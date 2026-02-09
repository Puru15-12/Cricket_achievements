package com.cricket.service.responseMapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.Achievement;
import com.cricket.api.model.CreateAchievementResponse;
import com.cricket.api.model.CreatePlayerMilestoneResponse;
import com.cricket.api.model.Ground;
import com.cricket.api.model.Player;
import com.cricket.repository.entities.Achievements;
import com.cricket.repository.entities.PlayerMilestones;

import java.util.List;
import java.util.stream.Collectors;

public class PlayerAchievementEntityMapper {

    // setter flow mappings for response
    public static ResponseEntity<CreateAchievementResponse> mapToCreateAchievementResponse(Achievements achievementEntity) {
        if(achievementEntity == null) {
            return null;
        }

        CreateAchievementResponse response = new CreateAchievementResponse()
                .id(achievementEntity.getId());

        return ResponseEntity.status(201).body(response);
    }

    // getter flow mappings for response
    public static List<Achievement> mapToApiResponse(List<Achievements> achievementsList) {
        return achievementsList.stream()
                .map(achievements -> new Achievement()
                        .id(achievements.getId())
                        .player(mapToApiPlayer(achievements.getPlayer()))
                        .ground(mapToApiGround(achievements.getGround()))
                        .category(
                                Achievement.CategoryEnum.valueOf(
                                        achievements.getCategory().name().toUpperCase()
                                )
                        )
                        .achievementType(
                                Achievement.AchievementTypeEnum.valueOf(
                                        achievements.getAchievementType().name().toUpperCase()
                                )
                        )
                        .description(achievements.getDescription())
                        ._localDate(achievements.getAchievementDate())
                        .opposition(
                                achievements.getOpponentCountry() != null
                                        ? achievements.getOpponentCountry().name()
                                        : null
                        )
                )
                .collect(Collectors.toList());
    }

    public static Player mapToApiPlayer(com.cricket.repository.entities.Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        return new Player()
                .id(playerEntity.getId())
                .name(playerEntity.getName())
                .country(playerEntity.getCountry().name())
                .battingStyle(playerEntity.getBattingStyle())
                .bowlingStyle(playerEntity.getBowlingStyle())
                .team(playerEntity.getTeam());
    }

    public static Ground mapToApiGround(com.cricket.repository.entities.Ground groundEntity) {
        if (groundEntity == null) {
            return null;
        }
        return new Ground()
                .id(groundEntity.getId())
                .name(groundEntity.getName())
                .country(groundEntity.getCountry().name())
                .city(groundEntity.getCity());
    }
}
