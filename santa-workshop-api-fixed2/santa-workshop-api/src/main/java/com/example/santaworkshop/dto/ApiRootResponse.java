package com.example.santaworkshop.dto;

import java.time.Instant;
import java.util.List;

public record ApiRootResponse(
        String name,
        String version,
        Instant serverTime,
        List<String> resources
) {}
