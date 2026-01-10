package com.cricket.service.mapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.Achievement;
import com.cricket.api.model.CreateAchievementRequest;
import com.cricket.api.model.CreateAchievementResponse;
import com.cricket.api.model.CreateGroundRequest;
import com.cricket.api.model.CreateGroundResponse;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.Ground;
import com.cricket.api.model.Player;
import com.cricket.repository.entities.Achievements;

import java.util.List;
import java.util.stream.Collectors;

public class ResponseMapper {

    public static List<Achievement> mapToApiResponse(List<Achievements> achievementsList) {
        return achievementsList.stream()
                .map(achievements -> Achievement.builder()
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
                        .build()
                )
                .collect(Collectors.toList());
    }

    public static Player mapToApiPlayer(com.cricket.repository.entities.Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        return Player.builder()
                .id(playerEntity.getId())
                .name(playerEntity.getName())
                .country(playerEntity.getCountry().name())
                .battingStyle(playerEntity.getBattingStyle())
                .bowlingStyle(playerEntity.getBowlingStyle())
                .build();
    }

    public static Ground mapToApiGround(com.cricket.repository.entities.Ground groundEntity) {
        if (groundEntity == null) {
            return null;
        }
        return Ground.builder()
                .id(groundEntity.getId())
                .name(groundEntity.getName())
                .country(groundEntity.getCountry().name())
                .city(groundEntity.getCity())
                .build();
    }

    public static com.cricket.repository.entities.Player mapToEntityPlayer(CreatePlayerRequest player) {
        if (player == null) {
            return null;
        }

        return com.cricket.repository.entities.Player.builder()
                .name(player.getName())
                .country(player.getCountry() != null
                        ? com.cricket.repository.entities.Country.valueOf(player.getCountry().toUpperCase())
                        : null)
                .battingStyle(player.getBattingStyle())
                .bowlingStyle(player.getBowlingStyle())
                .team(player.getTeam())
                .build();
    }


    public static ResponseEntity<CreatePlayerResponse> apiResponsePlayerMapper(com.cricket.repository.entities.Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        CreatePlayerResponse response = CreatePlayerResponse.builder()
                .id(playerEntity.getId())
                .build();

        return ResponseEntity.status(201).body(response);
    }


    public static com.cricket.repository.entities.Ground mapToRepoGround(CreateGroundRequest request) {
        if(request == null) {
            return null;
        }

        return com.cricket.repository.entities.Ground.builder()
                .name(request.getName())
                .city(request.getCity())
                .country(request.getCountry() != null
                        ? com.cricket.repository.entities.Country.valueOf(request.getCountry().toUpperCase())
                        : null)
                .build();
    }

    public static ResponseEntity<CreateGroundResponse> mapToGroundResponse(com.cricket.repository.entities.Ground groundEntity) {
        if(groundEntity == null) {
            return null;
        }

        CreateGroundResponse response = CreateGroundResponse.builder()
                .id(groundEntity.getId())
                .build();

        return ResponseEntity.status(201).body(response);
    }

    public static com.cricket.repository.entities.Player mapToRepoPlayerFromAchievement(Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        assert playerEntity.getCountry() != null;
        return com.cricket.repository.entities.Player.builder()
                .name(playerEntity.getName())
                .country(com.cricket.repository.entities.Country.valueOf(playerEntity.getCountry().toUpperCase()))
                .battingStyle(playerEntity.getBattingStyle())
                .bowlingStyle(playerEntity.getBowlingStyle())
                .team(playerEntity.getTeam())
                .build();
    }

    public static com.cricket.repository.entities.Ground mapToRepoGroundFromAchievement(Ground groundEntity) {
        if (groundEntity == null) {
            return null;
        }
        assert groundEntity.getCountry() != null;
        return com.cricket.repository.entities.Ground.builder()
                .name(groundEntity.getName())
                .country(com.cricket.repository.entities.Country.valueOf(groundEntity.getCountry().toUpperCase()))
                .city(groundEntity.getCity())
                .build();
    }

    public static Achievements mapToAchievementRepoRequest (CreateAchievementRequest request) {
        if(request == null) {
            return null;
        }

        return Achievements.builder()
                .player(com.cricket.repository.entities.Player.builder().build())
                .ground(com.cricket.repository.entities.Ground.builder().build())
                .category(com.cricket.repository.entities.Category.valueOf(request.getCategory().name().toUpperCase()))
                .achievementType(com.cricket.repository.entities.AchievementType.valueOf(request.getAchievementType().name().toUpperCase()))
                .description(request.getDescription())
                .achievementDate(request.getLocalDate())
                .opponentCountry(com.cricket.repository.entities.Country.valueOf(request.getOpposition().toUpperCase()))
                .build();
    }

    public static ResponseEntity<CreateAchievementResponse> mapToCreateAchievementResponse(Achievements achievementEntity) {
        if(achievementEntity == null) {
            return null;
        }

        CreateAchievementResponse response = CreateAchievementResponse.builder()
                .id(achievementEntity.getId())
                .build();

        return ResponseEntity.status(201).body(response);
    }
}
