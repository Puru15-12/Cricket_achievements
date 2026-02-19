package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerFormatRecords;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlayerFormatRecordsRepository extends JpaRepository<PlayerFormatRecords, String> {

    Optional<List<PlayerFormatRecords>> findByPlayerId(String playerId);
}
