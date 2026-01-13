package com.cricket.service.mapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.Achievement;
import com.cricket.api.model.CreateAchievementRequest;
import com.cricket.api.model.CreateAchievementResponse;
import com.cricket.api.model.CreateGroundRequest;
import com.cricket.api.model.CreateGroundResponse;
import com.cricket.api.model.CreatePlayerAchievementRequest;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.Ground;
import com.cricket.api.model.Player;
import com.cricket.repository.entities.Achievements;
import com.cricket.repository.entities.PlayerAchievements;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

public class ResponseMapper {

    public record BattingPerformance(int runs, boolean notOut) {}

    public record BowlingPerformance(int wickets, int runsConceded) {}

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

    public static com.cricket.repository.entities.Player mapToEntityPlayer(CreatePlayerRequest player) {
        if (player == null) {
            return null;
        }

        return com.cricket.repository.entities.Player.builder()
                .name(player.getName())
                .fullName(player.getFullName())
                .nickname(player.getNickname())
                .country(player.getCountry() != null
                        ? com.cricket.repository.entities.Country.valueOf(player.getCountry().toUpperCase())
                        : null)
                .battingStyle(player.getBattingStyle())
                .bowlingStyle(player.getBowlingStyle())
                .team(player.getTeam())
                .dateOfBirth(player.getDateOfBirth())
                .birthPlace(player.getBirthPlace())
                .heightCm(player.getHeight())
                .jerseyNumber(player.getJerseyNumber())
                .imageUrl(player.getImageUrl())
                .countryFlag(player.getCountryFlag())
                .build();
    }


    public static ResponseEntity<CreatePlayerResponse> apiResponsePlayerMapper(com.cricket.repository.entities.Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        CreatePlayerResponse response = new CreatePlayerResponse()
                .id(playerEntity.getId());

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

        CreateGroundResponse response = new CreateGroundResponse()
                .id(groundEntity.getId());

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

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode performance;

        if (request.getBattingPerformance() != null) {
            performance = objectMapper.valueToTree(
                    request.getBattingPerformance()
            );
        } else if (request.getBowlingPerformance() != null) {
            performance = objectMapper.valueToTree(
                    request.getBowlingPerformance()
            );
        } else {
            throw new IllegalArgumentException(
                    "Either batting or bowling performance must be provided"
            );
        }


        return Achievements.builder()
                .player(com.cricket.repository.entities.Player.builder().build())
                .ground(com.cricket.repository.entities.Ground.builder().build())
                .category(com.cricket.repository.entities.Category.valueOf(request.getCategory().name().toUpperCase()))
                .achievementType(com.cricket.repository.entities.AchievementType.valueOf(request.getAchievementType().name().toUpperCase()))
                .description(request.getDescription())
                .achievementDate(request.getLocalDate())
                .opponentCountry(com.cricket.repository.entities.Country.valueOf(request.getOpposition().toUpperCase()))
                .performance(performance)
                .build();
    }

    public static ResponseEntity<CreateAchievementResponse> mapToCreateAchievementResponse(Achievements achievementEntity) {
        if(achievementEntity == null) {
            return null;
        }

        CreateAchievementResponse response = new CreateAchievementResponse()
                .id(achievementEntity.getId());

        return ResponseEntity.status(201).body(response);
    }


    public static ResponseEntity<PlayerAchievements> mapToEntityPlayerAchievement(CreatePlayerAchievementRequest request) {

        if(request == null) {
            return null;
        }

        PlayerAchievements playerAchievements = PlayerAchievements.builder()
                .title(request.getTitle())
                .year(request.getYear())
                .description(null) // Assuming description is handled elsewhere
                .build();

        return ResponseEntity.status(201).body(playerAchievements);
    }
}
