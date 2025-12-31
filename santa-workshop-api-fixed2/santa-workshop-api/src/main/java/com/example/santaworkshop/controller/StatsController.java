package com.example.santaworkshop.controller;

import com.example.santaworkshop.dto.StatsResponse;
import com.example.santaworkshop.service.StatsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("/api/stats")
    public StatsResponse stats() {
        return statsService.getStats();
    }
}
