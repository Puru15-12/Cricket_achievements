package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerMilestones;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerMilestoneRepository extends JpaRepository<PlayerMilestones, String> {

    Optional<List<PlayerMilestones>> findByPlayerId(String playerId);
}
