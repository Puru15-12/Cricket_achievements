package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerCareerHighlights;

@Repository
public interface PlayerCareerHighlightsRepository extends JpaRepository<PlayerCareerHighlights, String> {
}
