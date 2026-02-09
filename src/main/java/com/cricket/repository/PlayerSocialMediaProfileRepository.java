package com.cricket.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.cricket.repository.entities.PlayerSocialMediaProfile;

@Repository
public interface PlayerSocialMediaProfileRepository extends JpaRepository<PlayerSocialMediaProfile, String> {
}
