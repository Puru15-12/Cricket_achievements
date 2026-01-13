package com.cricket.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import com.cricket.api.GroundApi;
import com.cricket.api.model.CreateGroundRequest;
import com.cricket.api.model.CreateGroundResponse;
import com.cricket.service.GroundService;

@RestController
public class GroundController implements GroundApi {

    private final GroundService groundService;

    public GroundController(GroundService groundService) {
        this.groundService = groundService;
    }

    @Override
    public ResponseEntity<CreateGroundResponse> createGround(CreateGroundRequest createGroundRequest) {
        return groundService.createGround(createGroundRequest);
    }
}
