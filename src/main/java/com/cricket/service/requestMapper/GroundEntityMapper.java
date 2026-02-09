package com.cricket.service.requestMapper;

import com.cricket.api.model.CreateGroundRequest;

public class GroundEntityMapper {

    public static com.cricket.repository.entities.Ground mapToRepoGround(CreateGroundRequest request) {
        if(request == null) {
            return null;
        }

        return com.cricket.repository.entities.Ground.builder()
                .name(request.getName())
                .city(request.getCity())
                .country(request.getCountry() != null
                        ? com.cricket.repository.entities.Country.valueOf(request.getCountry().toUpperCase())
                        : null)
                .build();
    }
}
