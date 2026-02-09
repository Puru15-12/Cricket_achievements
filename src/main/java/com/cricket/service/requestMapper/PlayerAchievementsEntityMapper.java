package com.cricket.service.requestMapper;

import com.cricket.api.model.CreateAchievementRequest;
import com.cricket.repository.entities.Achievements;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PlayerAchievementsEntityMapper {

    // Setter flow mappings - API request to Repository entity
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

    // Getter flow mappings can be added here if needed in the future

}
