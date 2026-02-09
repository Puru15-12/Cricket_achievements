package com.cricket.service.requestMapper;

import com.cricket.api.model.CreatePlayerRequest;

public class PlayerEntityMapper {

    // Setter flow mappings - API request to Repository entity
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

    // Getter flow mappings can be added here if needed in the future
}
