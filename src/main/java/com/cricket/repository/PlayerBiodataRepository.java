package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerBiodata;

@Repository
public interface PlayerBiodataRepository extends JpaRepository<PlayerBiodata, String> {
}
