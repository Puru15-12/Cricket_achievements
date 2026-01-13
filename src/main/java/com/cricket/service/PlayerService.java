package com.cricket.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cricket.api.model.CreatePlayerAchievementRequest;
import com.cricket.api.model.CreatePlayerAchievementResponse;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.Player;
import com.cricket.repository.PlayerRepository;
import com.cricket.repository.entities.PlayerAchievements;
import com.cricket.service.mapper.ResponseMapper;

import java.util.List;

import static com.cricket.service.mapper.ResponseMapper.apiResponsePlayerMapper;
import static com.cricket.service.mapper.ResponseMapper.mapToEntityPlayer;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Transactional
    public ResponseEntity<CreatePlayerResponse> createPlayer(CreatePlayerRequest player) {

        com.cricket.repository.entities.Player repoPlayer = mapToEntityPlayer(player);
        com.cricket.repository.entities.Player repoResponse = playerRepository.save(repoPlayer);

       return apiResponsePlayerMapper(repoResponse);
    }
    //
    //@Override
    //public ResponseEntity<CreatePlayerAchievementResponse> createPlayerAchievement(CreatePlayerAchievementRequest createPlayerAchievementRequest) {
    //
    //    PlayerAchievements playerAchievements = mapToEntityPlayerAchievement(createPlayerAchievementRequest);
    //}
}
