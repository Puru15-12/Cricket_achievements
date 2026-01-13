package com.cricket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.cricket.api.PlayersApi;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.service.PlayerService;

@RestController
public class PlayerController implements PlayersApi {

    private final PlayerService playerService;

    public PlayerController(PlayerService playersService) {
        this.playerService = playersService;
    }

    @Override
    public ResponseEntity<CreatePlayerResponse> createPlayer(CreatePlayerRequest createPlayerRequest) {
        return playerService.createPlayer(createPlayerRequest);
    }
    //
    //@Override
    //public ResponseEntity<CreatePlayerAchievementResponse> createPlayerAchievement(CreatePlayerAchievementRequest createPlayerAchievementRequest) {
    //    return playerService.createPlayerAchievement(createPlayerAchievementRequest);
    //}
}
