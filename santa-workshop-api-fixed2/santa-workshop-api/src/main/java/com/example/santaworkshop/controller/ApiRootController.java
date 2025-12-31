package com.example.santaworkshop.controller;

import com.example.santaworkshop.dto.ApiRootResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;

@RestController
public class ApiRootController {

    @GetMapping("/api")
    public ApiRootResponse root() {
        return new ApiRootResponse(
                "Santa's Workshop API",
                "1.0.0",
                Instant.now(),
                List.of("gifts", "elves", "deliveries", "stats")
        );
    }
}
