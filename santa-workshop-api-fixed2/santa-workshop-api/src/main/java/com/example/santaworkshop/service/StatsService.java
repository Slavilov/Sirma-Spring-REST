package com.example.santaworkshop.service;

import com.example.santaworkshop.dto.StatsResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class StatsService {
    private final GiftService giftService;
    private final DeliveryService deliveryService;

    public StatsService(GiftService giftService, DeliveryService deliveryService) {
        this.giftService = giftService;
        this.deliveryService = deliveryService;
    }

    public StatsResponse getStats() {
        Map<String, Long> gifts = giftService.countByStatus();
        Map<String, Long> deliveries = deliveryService.countByStatus();
        return new StatsResponse(gifts, deliveries);
    }
}
