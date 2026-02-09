package com.cricket.service.requestMapper;

import com.cricket.api.model.CreatePlayerBiodataRequest;
import com.cricket.api.model.CreatePlayerCareerHighlightRequest;
import com.cricket.api.model.CreatePlayerFormatStatsRequest;
import com.cricket.api.model.CreatePlayerMilestoneRequest;
import com.cricket.api.model.CreatePlayerSocialMediaRequest;
import com.cricket.repository.entities.PlayerBiodata;
import com.cricket.repository.entities.PlayerCareerHighlights;
import com.cricket.repository.entities.PlayerFormatRecords;
import com.cricket.repository.entities.PlayerMilestones;
import com.cricket.repository.entities.PlayerSocialMediaProfile;
import com.cricket.repository.entities.SocialMediaPlatform;

import static com.cricket.Utils.Mappers.mapFormat;

public class PlayerProfileEntityMapper {

    // Setter flow mappings request flow - API request to Repository entity
    public static PlayerMilestones mapToEntityPlayerMilestone(CreatePlayerMilestoneRequest createPlayerMilestoneRequest) {
        if(createPlayerMilestoneRequest == null) {
            return null;
        }

        com.cricket.repository.entities.Player playerRef = new com.cricket.repository.entities.Player();
        playerRef.setId(createPlayerMilestoneRequest.getPlayerId());
        return PlayerMilestones.builder()
                .player(playerRef)
                .title(createPlayerMilestoneRequest.getTitle())
                .year(createPlayerMilestoneRequest.getYear())
                .description(createPlayerMilestoneRequest.getDescription())
                .build();
    }

    public static PlayerBiodata mapToEntityPlayerBiodata(CreatePlayerBiodataRequest createPlayerBiodataRequest) {
        if (createPlayerBiodataRequest == null) {
            return null;
        }

        com.cricket.repository.entities.Player playerRef = new com.cricket.repository.entities.Player();
        playerRef.setId(createPlayerBiodataRequest.getPlayerId());
        return PlayerBiodata.builder()
                .player(playerRef)
                .biography(createPlayerBiodataRequest.getBiography())
                .build();
    }

    public static PlayerFormatRecords mapToEntityPlayerFormatStats(CreatePlayerFormatStatsRequest createPlayerFormatStatsRequest) {
        if (createPlayerFormatStatsRequest == null) {
            return null;
        }

        com.cricket.repository.entities.Player playerRef = new com.cricket.repository.entities.Player();
        playerRef.setId(createPlayerFormatStatsRequest.getPlayerId());

        return PlayerFormatRecords.builder()
                .player(playerRef)
                .format(mapFormat(createPlayerFormatStatsRequest.getFormat().name()))
                .matches(createPlayerFormatStatsRequest.getMatches())
                .innings(createPlayerFormatStatsRequest.getInnings())
                .runs(createPlayerFormatStatsRequest.getRuns())
                .highestScore(createPlayerFormatStatsRequest.getHighestScore())
                .average(createPlayerFormatStatsRequest.getAverage())
                .strikeRate(createPlayerFormatStatsRequest.getStrikeRate())
                .hundreds(createPlayerFormatStatsRequest.getHundreds())
                .fifties(createPlayerFormatStatsRequest.getFifties())
                .wickets(createPlayerFormatStatsRequest.getWickets())
                .bestBowling(createPlayerFormatStatsRequest.getBestBowling())
                .debutDate(createPlayerFormatStatsRequest.getDebutDate())
                .debutAgainst(createPlayerFormatStatsRequest.getDebutAgainst())
                .debutVenue(createPlayerFormatStatsRequest.getDebutVenue())
                .build();
    }

    public static PlayerSocialMediaProfile mapToEntityPlayerSocialMedia(CreatePlayerSocialMediaRequest createPlayerSocialMediaRequest) {
        if (createPlayerSocialMediaRequest == null) {
            return null;
        }

        com.cricket.repository.entities.Player playerRef = new com.cricket.repository.entities.Player();
        playerRef.setId(createPlayerSocialMediaRequest.getPlayerId());

        return PlayerSocialMediaProfile.builder()
                .player(playerRef)
                .platform(SocialMediaPlatform.valueOf(createPlayerSocialMediaRequest.getPlatform().name().toUpperCase()))
                .url(createPlayerSocialMediaRequest.getUrl())
                .username(createPlayerSocialMediaRequest.getUsername())
                .followers(createPlayerSocialMediaRequest.getFollowers())
                .build();
    }

    public static PlayerCareerHighlights mapToEntityPlayerCareerHighlight(CreatePlayerCareerHighlightRequest createPlayerCareerHighlightRequest) {
        if (createPlayerCareerHighlightRequest == null) {
            return null;
        }

        com.cricket.repository.entities.Player playerRef = new com.cricket.repository.entities.Player();
        playerRef.setId(createPlayerCareerHighlightRequest.getPlayerId());

        return PlayerCareerHighlights.builder()
                .player(playerRef)
                .careerHighlights(createPlayerCareerHighlightRequest.getHighlights())
                .build();
    }

    // Getter flow mappings for request flow can be added here if needed in the future
}
