package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.Achievements;
import com.cricket.repository.entities.Category;

import java.util.List;

@Repository
public interface AchievementRepository extends JpaRepository<Achievements, String> {

    @Query("SELECT a FROM Achievements a WHERE " +
            "(:playerId IS NULL OR a.player.id = :playerId) AND " +
            "(:category IS NULL OR a.category = :category)")
    List<Achievements> findByOptionalFilters(
            @Param("playerId") String playerId,
            @Param("category") Category category
    );
}