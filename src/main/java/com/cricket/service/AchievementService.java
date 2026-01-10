package com.cricket.service;

import org.apache.logging.log4j.util.InternalException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.cricket.api.model.Achievement;
import com.cricket.api.model.CreateAchievementRequest;
import com.cricket.api.model.CreateAchievementResponse;
import com.cricket.repository.AchievementRepository;
import com.cricket.repository.PlayerRepository;
import com.cricket.repository.GroundRepository;
import com.cricket.repository.entities.Achievements;
import com.cricket.repository.entities.Category;
import com.cricket.repository.entities.Ground;
import com.cricket.repository.entities.Player;

import java.util.List;
import java.util.Optional;

import static com.cricket.service.mapper.ResponseMapper.mapToAchievementRepoRequest;
import static com.cricket.service.mapper.ResponseMapper.mapToApiResponse;
import static com.cricket.service.mapper.ResponseMapper.mapToCreateAchievementResponse;
import static com.cricket.service.mapper.ResponseMapper.mapToRepoPlayerFromAchievement;
import static com.cricket.service.mapper.ResponseMapper.mapToRepoGroundFromAchievement;

@Service
public class AchievementService {

    private final AchievementRepository achievementRepository;
    private final PlayerRepository playerRepository;
    private final GroundRepository groundRepository;

    public AchievementService(AchievementRepository achievementRepository,
                            PlayerRepository playerRepository,
                            GroundRepository groundRepository) {
        this.achievementRepository = achievementRepository;
        this.playerRepository = playerRepository;
        this.groundRepository = groundRepository;
    }

    public List<Achievement> getAllAchievements(String playerId, Category category) {
       List<Achievements> achievements = achievementRepository.findByOptionalFilters(playerId, category);

       return mapToApiResponse(achievements);
    }

    public ResponseEntity<CreateAchievementResponse> createAchievement(CreateAchievementRequest createAchievementRequest) {

        if(createAchievementRequest.getPlayerId() == null) {
            throw new InternalException("Player ID should not be null when creating a new achievement");
        }

        if(createAchievementRequest.getGroundId() == null) {
            throw new InternalException("Ground ID should not be null when creating a new achievement");
        }

        Optional<Player> player = playerRepository.findById(createAchievementRequest.getPlayerId());
        Optional<Ground> ground = groundRepository.findById(createAchievementRequest.getGroundId());

        Achievements achievement = mapToAchievementRepoRequest(createAchievementRequest);
        player.ifPresent(achievement::setPlayer);
        ground.ifPresent(achievement::setGround);

        Achievements response = achievementRepository.save(achievement);
        return mapToCreateAchievementResponse(response);
    }
}