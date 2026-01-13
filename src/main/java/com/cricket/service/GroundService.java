package com.cricket.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.cricket.api.model.CreateGroundRequest;
import com.cricket.api.model.CreateGroundResponse;
import com.cricket.repository.GroundRepository;
import com.cricket.repository.entities.Ground;

import static com.cricket.service.mapper.ResponseMapper.mapToGroundResponse;
import static com.cricket.service.mapper.ResponseMapper.mapToRepoGround;

@Service
public class GroundService {

    private final GroundRepository groundRepository;

    public GroundService(GroundRepository groundRepository) {
        this.groundRepository = groundRepository;
    }

    public ResponseEntity<CreateGroundResponse> createGround(CreateGroundRequest createGroundRequest) {
        Ground ground = mapToRepoGround(createGroundRequest);

        Ground response = groundRepository.save(ground);

        return mapToGroundResponse(response);
    }
}
