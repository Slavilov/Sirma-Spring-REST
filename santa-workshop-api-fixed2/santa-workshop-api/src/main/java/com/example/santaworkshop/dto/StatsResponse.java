package com.example.santaworkshop.dto;

import java.util.Map;

public record StatsResponse(
        Map<String, Long> giftsByStatus,
        Map<String, Long> deliveriesByStatus
) {}
