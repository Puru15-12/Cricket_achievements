package com.cricket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.cricket.api.PlayersApi;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.Player;
import com.cricket.service.PlayerService;

import java.util.List;

@RestController
public class PlayerController implements PlayersApi {

    private final PlayerService playerService;

    public PlayerController(PlayerService playersService) {
        this.playerService = playersService;
    }

    @Override
    public ResponseEntity<CreatePlayerResponse> playersPost(CreatePlayerRequest player) {
        return playerService.createPlayer(player);
    }

    @Override
    public ResponseEntity<List<Player>> playersGet() {
        // Implementation for getting player details can be added here
        return playerService.getAllPlayers();
    }
}
