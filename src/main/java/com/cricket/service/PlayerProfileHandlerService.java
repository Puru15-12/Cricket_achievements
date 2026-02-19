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
import com.cricket.api.model.PlayerBiodataResponse;
import com.cricket.api.model.PlayerCareerHighlightResponse;
import com.cricket.api.model.PlayerCareerHighlightResponseCareerHighlightsInner;
import com.cricket.api.model.PlayerFormatStatsResponse;
import com.cricket.api.model.PlayerFormatStatsResponseFormatStatsInner;
import com.cricket.api.model.PlayerMilestonesResponse;
import com.cricket.api.model.PlayerMilestonesResponseMilestonesInner;
import com.cricket.api.model.PlayerProfileOverallResponse;
import com.cricket.api.model.PlayerProfileResponse;
import com.cricket.api.model.PlayerSocialMediaResponse;
import com.cricket.api.model.PlayerSocialMediaResponseSocialMediaInner;
import com.cricket.repository.PlayerBiodataRepository;
import com.cricket.repository.PlayerCareerHighlightsRepository;
import com.cricket.repository.PlayerFormatRecordsRepository;
import com.cricket.repository.PlayerMilestoneRepository;
import com.cricket.repository.PlayerRepository;
import com.cricket.repository.PlayerSocialMediaProfileRepository;
import com.cricket.repository.entities.Player;
import com.cricket.repository.entities.PlayerBiodata;
import com.cricket.repository.entities.PlayerCareerHighlights;
import com.cricket.repository.entities.PlayerFormatRecords;
import com.cricket.repository.entities.PlayerMilestones;
import com.cricket.repository.entities.PlayerSocialMediaProfile;

import java.util.List;
import java.util.Optional;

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
    private final PlayerRepository playerRepository;

    public PlayerProfileHandlerService(PlayerFormatRecordsRepository playerFormatRecordsRepository,
                                       PlayerBiodataRepository playerBiodataRepository,
                                       PlayerSocialMediaProfileRepository playerSocialMediaProfileRepository,
                                       PlayerCareerHighlightsRepository playerCareerHighlightsRepository,
                                       PlayerMilestoneRepository playerMilestoneRepository,
                                       PlayerRepository playerRepository) {
        this.playerFormatRecordsRepository = playerFormatRecordsRepository;
        this.playerBiodataRepository = playerBiodataRepository;
        this.playerSocialMediaProfileRepository = playerSocialMediaProfileRepository;
        this.playerCareerHighlightsRepository = playerCareerHighlightsRepository;
        this.playerMilestoneRepository = playerMilestoneRepository;
        this.playerRepository = playerRepository;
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

    public ResponseEntity<PlayerProfileOverallResponse> getPlayerProfile(String playerId) {

        PlayerProfileResponse playerProfileResponse = getPlayerProfileResponse(playerId);
        if(playerProfileResponse == null) {
            return ResponseEntity.notFound().build();
        }

        PlayerProfileOverallResponse response = new PlayerProfileOverallResponse(playerId);
        response.profile(playerProfileResponse);
        response.biodata(getPlayerBiodata(playerId));
        response.socialMedia(getPlayerSocialMediaProfile(playerId));
        response.careerHighlights(getPlayerCareerHighlights(playerId));
        response.formatStats(getPlayerFormatRecords(playerId));
        response.milestones(getPlayerMilestones(playerId));

        return ResponseEntity.ok(response);
    }

    private PlayerProfileResponse getPlayerProfileResponse(String playerId) {
        Optional<Player> player = playerRepository.findById(playerId);
        return player.map(
                value -> {
                    PlayerProfileResponse response = new PlayerProfileResponse();
                    response.playerId(value.getId());
                    response.name(value.getName());
                    response.fullName(value.getFullName());
                    response.nickname(value.getNickname());
                    response.dateOfBirth(value.getDateOfBirth());
                    response.birthPlace(value.getBirthPlace());
                    response.country(value.getCountry().name());
                    response.battingStyle(value.getBattingStyle());
                    response.bowlingStyle(value.getBowlingStyle());
                    response.jerseyNumber(value.getJerseyNumber());
                    response.height(value.getHeightCm().toString());
                    response.team(value.getTeam());
                    response.imageUrl(value.getImageUrl());
                    response.countryFlag(value.getCountryFlag());
                    return response;
                }
        ).orElse(null);
    }

    private PlayerBiodataResponse getPlayerBiodata(String playerId) {
        Optional<PlayerBiodata> playerBiodata = playerBiodataRepository.findById(playerId);

        return playerBiodata.map(
                value -> {
                    PlayerBiodataResponse response = new PlayerBiodataResponse();
                    response.playerId(value.getPlayer().getId());
                    response.biography(value.getBiography());
                    return response;
                }
        ).orElse(null);
    }

    private PlayerSocialMediaResponse getPlayerSocialMediaProfile(String playerId) {
        Optional<List<PlayerSocialMediaProfile>> playerSocialMediaProfile = playerSocialMediaProfileRepository.findByPlayerId(playerId);

        return playerSocialMediaProfile.map(
                value -> {
                    PlayerSocialMediaResponse response = new PlayerSocialMediaResponse();
                    response.playerId(value.getFirst().getId());
                    response.socialMedia(
                            value.stream().map(profile -> {
                                PlayerSocialMediaResponseSocialMediaInner socialMedia = new PlayerSocialMediaResponseSocialMediaInner();
                                socialMedia.platform(PlayerSocialMediaResponseSocialMediaInner.PlatformEnum.valueOf(profile.getPlatform().toString()));
                                socialMedia.url(profile.getUrl());
                                socialMedia.username(profile.getUsername());
                                socialMedia.followers(profile.getFollowers());
                                return socialMedia;
                            }).toList()
                    );
                    return response;
                }
        ).orElse(null);
    }

    private PlayerCareerHighlightResponse getPlayerCareerHighlights(String playerId) {
        Optional<PlayerCareerHighlights> playerCareerHighlights = playerCareerHighlightsRepository.findByPlayerId(playerId);

        return playerCareerHighlights.map(
                value -> {
                    PlayerCareerHighlightResponse response = new PlayerCareerHighlightResponse();
                    response.playerId(value.getPlayer().getId());
                    response.careerHighlights(
                            value.getCareerHighlights().stream().map(highlight -> {
                                PlayerCareerHighlightResponseCareerHighlightsInner careerHighlight = new PlayerCareerHighlightResponseCareerHighlightsInner();
                                careerHighlight.highlight(highlight);
                                return careerHighlight;
                            }).toList()
                    );
                    return response;
                }
        ).orElse(null);
    }

    private PlayerFormatStatsResponse getPlayerFormatRecords(String playerId) {
        Optional<List<PlayerFormatRecords>> playerFormatRecords = playerFormatRecordsRepository.findByPlayerId(playerId);

        return playerFormatRecords.map(
                value -> {
                    PlayerFormatStatsResponse response = new PlayerFormatStatsResponse();
                    response.playerId(value.getFirst().getId());
                    response.formatStats(
                            value.stream().map(formatStat -> {
                                PlayerFormatStatsResponseFormatStatsInner formatStatsInner = new PlayerFormatStatsResponseFormatStatsInner();
                                formatStatsInner.format(PlayerFormatStatsResponseFormatStatsInner.FormatEnum.valueOf(formatStat.getFormat().toString()));
                                formatStatsInner.debutDate(formatStat.getDebutDate());
                                formatStatsInner.debutAgainst(formatStat.getDebutAgainst());
                                formatStatsInner.debutVenue(formatStat.getDebutVenue());
                                formatStatsInner.matches(formatStat.getMatches());
                                formatStatsInner.innings(formatStat.getInnings());
                                formatStatsInner.runs(formatStat.getRuns());
                                formatStatsInner.highestScore(formatStat.getHighestScore());
                                formatStatsInner.average(formatStat.getAverage());
                                formatStatsInner.strikeRate(formatStat.getStrikeRate());
                                formatStatsInner.hundreds(formatStat.getHundreds());
                                formatStatsInner.fifties(formatStat.getFifties());
                                formatStatsInner.wickets(formatStat.getWickets());
                                formatStatsInner.bestBowling(formatStat.getBestBowling());
                                return formatStatsInner;
                            }).toList()
                    );
                    return response;
                }
        ).orElse(null);
    }

    private PlayerMilestonesResponse getPlayerMilestones(String playerId) {
        Optional<List<PlayerMilestones>> playerMilestones = playerMilestoneRepository.findByPlayerId(playerId);

        return playerMilestones.map(
                value -> {
                    PlayerMilestonesResponse response = new PlayerMilestonesResponse();
                    response.playerId(value.getFirst().getId());
                    response.milestones(
                            value.stream().map(milestone -> {
                                PlayerMilestonesResponseMilestonesInner milestonesInner = new PlayerMilestonesResponseMilestonesInner();
                                milestonesInner.id(milestone.getId());
                                milestonesInner.title(milestone.getTitle());
                                milestonesInner.year(milestone.getYear());
                                milestonesInner.description(milestone.getDescription());
                                return milestonesInner;
                            }).toList()
                    );
                    return response;
                }
        ).orElse(null);
    }
}
