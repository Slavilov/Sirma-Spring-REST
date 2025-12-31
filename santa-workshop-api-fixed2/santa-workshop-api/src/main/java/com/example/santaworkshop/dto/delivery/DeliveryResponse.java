package com.example.santaworkshop.dto.delivery;

import com.example.santaworkshop.model.DeliveryStatus;

import java.time.Instant;
import java.util.List;

public record DeliveryResponse(
        Long id,
        String address,
        String recipientName,
        List<Long> giftIds,
        DeliveryStatus deliveryStatus,
        Instant estimatedArrival
) {}
