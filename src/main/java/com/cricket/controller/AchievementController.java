package com.cricket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.cricket.api.AchievementsApi;
import com.cricket.api.model.Achievement;
import com.cricket.api.model.CreateAchievementRequest;
import com.cricket.api.model.CreateAchievementResponse;
import com.cricket.repository.entities.Category;
import com.cricket.service.AchievementService;

import java.util.List;

import static com.cricket.Utils.Mappers.mapCategory;

@RestController
public class AchievementController implements AchievementsApi {

    private final AchievementService achievementService;

    public AchievementController(AchievementService achievementService) {
        this.achievementService = achievementService;
    }

    @Override
    public ResponseEntity<List<Achievement>> getAchievements(String playerId, String category) {
        Category mappedCategory = mapCategory(category);
        List<Achievement> achievements = achievementService.getAllAchievements(playerId, mappedCategory);
        return ResponseEntity.ok(achievements);
    }

    @Override
    public ResponseEntity<CreateAchievementResponse> createAchievement(CreateAchievementRequest createAchievementRequest) {
        return achievementService.createAchievement(createAchievementRequest);
    }

}