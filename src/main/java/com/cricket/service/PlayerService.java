package com.cricket.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cricket.api.model.CreatePlayerRequest;
import com.cricket.api.model.CreatePlayerResponse;
import com.cricket.api.model.Player;
import com.cricket.repository.PlayerRepository;
import com.cricket.repository.entities.PlayerBiodata;

import java.util.List;

import static com.cricket.service.requestMapper.PlayerEntityMapper.mapToEntityPlayer;
import static com.cricket.service.responseMapper.PlayerEntityMapper.apiResponsePlayerMapper;

@Service
public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Transactional
    public ResponseEntity<CreatePlayerResponse> createPlayer(CreatePlayerRequest player) {

        com.cricket.repository.entities.Player repoPlayer = mapToEntityPlayer(player);

        if(player.getBiodata() != null) {
            PlayerBiodata playerBiodata = new PlayerBiodata();
            playerBiodata.setPlayer(repoPlayer);
            playerBiodata.setBiography(player.getBiodata().getBiography());
            repoPlayer.setBiodata(playerBiodata);
        }
        com.cricket.repository.entities.Player repoResponse = playerRepository.save(repoPlayer);

       return apiResponsePlayerMapper(repoResponse);
    }

    public ResponseEntity<List<Player>> getPlayers() {
        List<com.cricket.repository.entities.Player> repoPlayers = playerRepository.findAll();
            List<Player> players = repoPlayers.stream()
                    .map(player -> new Player()
                            .id(player.getId())
                            .name(player.getName())
                            .country(player.getCountry().name())
                            .battingStyle(player.getBattingStyle())
                            .bowlingStyle(player.getBowlingStyle())
                            .team(player.getTeam()))
                    .toList();
        return ResponseEntity.ok(players);
    }
}
