package com.cricket.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cricket.api.model.CreatePlayerBiodataRequest;
import com.cricket.api.model.CreatePlayerBiodataResponse;
import com.cricket.api.model.CreatePlayerCareerHighlightRequest;
import com.cricket.api.model.CreatePlayerCareerHighlightResponse;
import com.cricket.api.model.CreatePlayerFormatStatsRequest;
import com.cricket.api.model.CreatePlayerFormatStatsResponse;
import com.cricket.api.model.CreatePlayerMilestoneRequest;
import com.cricket.api.model.CreatePlayerMilestoneResponse;
import com.cricket.api.model.CreatePlayerSocialMediaRequest;
import com.cricket.api.model.CreatePlayerSocialMediaResponse;
import com.cricket.repository.PlayerBiodataRepository;
import com.cricket.repository.PlayerCareerHighlightsRepository;
import com.cricket.repository.PlayerFormatRecordsRepository;
import com.cricket.repository.PlayerMilestoneRepository;
import com.cricket.repository.PlayerSocialMediaProfileRepository;
import com.cricket.repository.entities.PlayerBiodata;
import com.cricket.repository.entities.PlayerCareerHighlights;
import com.cricket.repository.entities.PlayerFormatRecords;
import com.cricket.repository.entities.PlayerMilestones;
import com.cricket.repository.entities.PlayerSocialMediaProfile;

import static com.cricket.service.requestMapper.PlayerProfileEntityMapper.mapToEntityPlayerBiodata;
import static com.cricket.service.requestMapper.PlayerProfileEntityMapper.mapToEntityPlayerCareerHighlight;
import static com.cricket.service.requestMapper.PlayerProfileEntityMapper.mapToEntityPlayerFormatStats;
import static com.cricket.service.requestMapper.PlayerProfileEntityMapper.mapToEntityPlayerMilestone;
import static com.cricket.service.requestMapper.PlayerProfileEntityMapper.mapToEntityPlayerSocialMedia;
import static com.cricket.service.responseMapper.PlayerProfileEntityMapper.apiResponsePlayerBiodataMapper;
import static com.cricket.service.responseMapper.PlayerProfileEntityMapper.apiResponsePlayerCareerHighlightMapper;
import static com.cricket.service.responseMapper.PlayerProfileEntityMapper.apiResponsePlayerFormatStatsMapper;
import static com.cricket.service.responseMapper.PlayerProfileEntityMapper.apiResponsePlayerMilestoneMapper;
import static com.cricket.service.responseMapper.PlayerProfileEntityMapper.apiResponsePlayerSocialMediaMapper;

@Service
public class PlayerProfileHandlerService {

    private final PlayerFormatRecordsRepository playerFormatRecordsRepository;
    private final PlayerBiodataRepository playerBiodataRepository;
    private final PlayerSocialMediaProfileRepository playerSocialMediaProfileRepository;
    private final PlayerCareerHighlightsRepository playerCareerHighlightsRepository;
    private final PlayerMilestoneRepository playerMilestoneRepository;

    public PlayerProfileHandlerService(PlayerFormatRecordsRepository playerFormatRecordsRepository,
                                       PlayerBiodataRepository playerBiodataRepository,
                                       PlayerSocialMediaProfileRepository playerSocialMediaProfileRepository,
                                       PlayerCareerHighlightsRepository playerCareerHighlightsRepository,
                                       PlayerMilestoneRepository playerMilestoneRepository) {
        this.playerFormatRecordsRepository = playerFormatRecordsRepository;
        this.playerBiodataRepository = playerBiodataRepository;
        this.playerSocialMediaProfileRepository = playerSocialMediaProfileRepository;
        this.playerCareerHighlightsRepository = playerCareerHighlightsRepository;
        this.playerMilestoneRepository = playerMilestoneRepository;
    }

     // Add methods to handle player profile related operations

    @Transactional
    public ResponseEntity<CreatePlayerMilestoneResponse> createPlayerMilestone(CreatePlayerMilestoneRequest createPlayerMilestoneRequest) {

        PlayerMilestones playerMilestones = mapToEntityPlayerMilestone(createPlayerMilestoneRequest);
        PlayerMilestones response = playerMilestoneRepository.save(playerMilestones);

        return apiResponsePlayerMilestoneMapper(response);
    }

     @Transactional
     public ResponseEntity<CreatePlayerBiodataResponse> createPlayerBiodata(CreatePlayerBiodataRequest createPlayerBiodataRequest) {

         PlayerBiodata playerBiodata = mapToEntityPlayerBiodata(createPlayerBiodataRequest);
         PlayerBiodata response = playerBiodataRepository.save(playerBiodata);

         return apiResponsePlayerBiodataMapper(response);
     }

    @Transactional
    public ResponseEntity<CreatePlayerCareerHighlightResponse> createPlayerCareerHighlight(CreatePlayerCareerHighlightRequest createPlayerCareerHighlightRequest) {

        PlayerCareerHighlights playerCareerHighlights = mapToEntityPlayerCareerHighlight(createPlayerCareerHighlightRequest);
        PlayerCareerHighlights response = playerCareerHighlightsRepository.save(playerCareerHighlights);

        return apiResponsePlayerCareerHighlightMapper(response);
    }

    @Transactional
    public ResponseEntity<CreatePlayerFormatStatsResponse> createPlayerFormatStats(CreatePlayerFormatStatsRequest createPlayerFormatStatsRequest) {

        PlayerFormatRecords playerFormatRecords = mapToEntityPlayerFormatStats(createPlayerFormatStatsRequest);
        PlayerFormatRecords response = playerFormatRecordsRepository.save(playerFormatRecords);

        return apiResponsePlayerFormatStatsMapper(response);
    }

    @Transactional
    public ResponseEntity<CreatePlayerSocialMediaResponse> createPlayerSocialMedia(CreatePlayerSocialMediaRequest createPlayerSocialMediaRequest) {

        PlayerSocialMediaProfile playerSocialMediaProfile = mapToEntityPlayerSocialMedia(createPlayerSocialMediaRequest);
        PlayerSocialMediaProfile response = playerSocialMediaProfileRepository.save(playerSocialMediaProfile);

        return apiResponsePlayerSocialMediaMapper(response);
    }
}
