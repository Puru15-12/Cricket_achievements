package com.cricket.service.responseMapper;

import org.springframework.http.ResponseEntity;
import com.cricket.api.model.CreatePlayerResponse;

public class PlayerEntityMapper {

    public static ResponseEntity<CreatePlayerResponse> apiResponsePlayerMapper(com.cricket.repository.entities.Player playerEntity) {
        if (playerEntity == null) {
            return null;
        }
        CreatePlayerResponse response = new CreatePlayerResponse()
                .id(playerEntity.getId());

        return ResponseEntity.status(201).body(response);
    }
}
