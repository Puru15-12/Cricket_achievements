package com.cricket.service.responseMapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.CreateGroundResponse;

public class GroundEntityMapper {

    public static ResponseEntity<CreateGroundResponse> mapToGroundResponse(com.cricket.repository.entities.Ground groundEntity) {
        if(groundEntity == null) {
            return null;
        }

        CreateGroundResponse response = new CreateGroundResponse()
                .id(groundEntity.getId());

        return ResponseEntity.status(201).body(response);
    }
}
