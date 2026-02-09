package com.cricket.service.responseMapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.CreatePlayerBiodataResponse;
import com.cricket.api.model.CreatePlayerCareerHighlightResponse;
import com.cricket.api.model.CreatePlayerFormatStatsResponse;
import com.cricket.api.model.CreatePlayerMilestoneResponse;
import com.cricket.api.model.CreatePlayerSocialMediaResponse;
import com.cricket.repository.entities.PlayerBiodata;
import com.cricket.repository.entities.PlayerCareerHighlights;
import com.cricket.repository.entities.PlayerFormatRecords;
import com.cricket.repository.entities.PlayerMilestones;
import com.cricket.repository.entities.PlayerSocialMediaProfile;

public class PlayerProfileEntityMapper {

    public static ResponseEntity<CreatePlayerMilestoneResponse> apiResponsePlayerMilestoneMapper(PlayerMilestones playerMilestones) {
        if (playerMilestones == null) {
            return null;
        }

        CreatePlayerMilestoneResponse response = new CreatePlayerMilestoneResponse()
                .id(playerMilestones.getId());

        return ResponseEntity.status(201).body(response);
    }

    public static ResponseEntity<CreatePlayerBiodataResponse> apiResponsePlayerBiodataMapper(PlayerBiodata response) {
        if (response == null) {
            return null;
        }

        CreatePlayerBiodataResponse apiResponse = new CreatePlayerBiodataResponse()
                .playerId(response.getId());

        return ResponseEntity.status(201).body(apiResponse);
    }

    public static ResponseEntity<CreatePlayerFormatStatsResponse> apiResponsePlayerFormatStatsMapper(PlayerFormatRecords response) {
        if (response == null) {
            return null;
        }

        CreatePlayerFormatStatsResponse apiResponse = new CreatePlayerFormatStatsResponse()
                .id(response.getId());

        return ResponseEntity.status(201).body(apiResponse);
    }

    public static ResponseEntity<CreatePlayerSocialMediaResponse> apiResponsePlayerSocialMediaMapper(PlayerSocialMediaProfile response) {
        if (response == null) {
            return null;
        }

        CreatePlayerSocialMediaResponse apiResponse = new CreatePlayerSocialMediaResponse()
                .id(response.getId());

        return ResponseEntity.status(201).body(apiResponse);
    }

    public static ResponseEntity<CreatePlayerCareerHighlightResponse> apiResponsePlayerCareerHighlightMapper(PlayerCareerHighlights response) {
        if (response == null) {
            return null;
        }

        CreatePlayerCareerHighlightResponse apiResponse = new CreatePlayerCareerHighlightResponse()
                .id(response.getId());

        return ResponseEntity.status(201).body(apiResponse);
    }
}
