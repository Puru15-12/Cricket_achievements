package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerSocialMediaProfile;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerSocialMediaProfileRepository extends JpaRepository<PlayerSocialMediaProfile, String> {

    Optional<List<PlayerSocialMediaProfile>> findByPlayerId(String playerId);
}
