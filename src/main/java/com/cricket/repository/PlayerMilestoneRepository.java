package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerMilestones;

@Repository
public interface PlayerMilestoneRepository extends JpaRepository<PlayerMilestones, String> {
}
