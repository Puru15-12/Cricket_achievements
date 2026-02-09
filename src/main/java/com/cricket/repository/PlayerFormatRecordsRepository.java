package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerFormatRecords;

@Repository
public interface PlayerFormatRecordsRepository extends JpaRepository<PlayerFormatRecords, String> {
}
