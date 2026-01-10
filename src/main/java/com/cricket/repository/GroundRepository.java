package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.Ground;

@Repository
public interface GroundRepository extends JpaRepository<Ground, String> {
}
