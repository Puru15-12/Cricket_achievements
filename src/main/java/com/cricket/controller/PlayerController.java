package com.cricket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.cricket.api.PlayersApi;
import com.cricket.api.model.CreatePlayerBiodataRequest;
import com.cricket.api.model.CreatePlayerBiodataResponse;
import com.cricket.api.model.CreatePlayerCareerHighlightRequest;
import com.cricket.api.model.CreatePlayerCareerHighlightResponse;
import com.cricket.api.model.CreatePlayerFormatStatsRequest;
import com.cricket.api.model.CreatePlayerFormatStatsResponse;
import com.cricket.api.model.CreatePlayerMilestoneRequest;
import com.cricket.api.model.CreatePlayerMilestoneResponse;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.CreatePlayerSocialMediaRequest;
import com.cricket.api.model.CreatePlayerSocialMediaResponse;
import com.cricket.api.model.Player;
import com.cricket.api.model.PlayerProfileOverallResponse;
import com.cricket.service.PlayerProfileHandlerService;
import com.cricket.service.PlayerService;

import java.util.List;

@RestController
public class PlayerController implements PlayersApi {

    private final PlayerService playerService;
    private final PlayerProfileHandlerService playerProfileHandlerService;

    public PlayerController(PlayerService playersService,
                            PlayerProfileHandlerService playerProfileHandlerService) {
        this.playerService = playersService;
        this.playerProfileHandlerService = playerProfileHandlerService;
    }

    @Override
    public ResponseEntity<CreatePlayerResponse> createPlayer(CreatePlayerRequest createPlayerRequest) {
        return playerService.createPlayer(createPlayerRequest);
    }

    @Override
    public ResponseEntity<CreatePlayerMilestoneResponse> createPlayerMilestone(CreatePlayerMilestoneRequest createPlayerMilestoneRequest) {
        return playerProfileHandlerService.createPlayerMilestone(createPlayerMilestoneRequest);
    }

    @Override
    public ResponseEntity<CreatePlayerCareerHighlightResponse> createPlayerCareerHighlight(CreatePlayerCareerHighlightRequest createPlayerCareerHighlightRequest) {
        return playerProfileHandlerService.createPlayerCareerHighlight(createPlayerCareerHighlightRequest);
    }

    @Override
    public ResponseEntity<CreatePlayerBiodataResponse> createPlayerBiodata(CreatePlayerBiodataRequest createPlayerBiodataRequest) {
        return playerProfileHandlerService.createPlayerBiodata(createPlayerBiodataRequest);
    }

    @Override
    public ResponseEntity<CreatePlayerFormatStatsResponse> createPlayerFormatStats(CreatePlayerFormatStatsRequest createPlayerFormatStatsRequest) {
        return playerProfileHandlerService.createPlayerFormatStats(createPlayerFormatStatsRequest);
    }

    @Override
    public ResponseEntity<CreatePlayerSocialMediaResponse> createPlayerSocialMedia(CreatePlayerSocialMediaRequest createPlayerSocialMediaRequest) {
        return playerProfileHandlerService.createPlayerSocialMedia(createPlayerSocialMediaRequest);
    }

    @Override
    public ResponseEntity<List<Player>> getPlayers() {
        return playerService.getPlayers();
    }

    @Override
    public ResponseEntity<PlayerProfileOverallResponse> getPlayerProfile(String playerId) {
        return playerProfileHandlerService.getPlayerProfile(playerId);
    }
}
