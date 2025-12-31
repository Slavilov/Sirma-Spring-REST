package com.example.santaworkshop.dto.gift;

import com.example.santaworkshop.model.GiftCategory;
import com.example.santaworkshop.model.GiftStatus;

import java.time.Instant;

public record GiftResponse(
        Long id,
        String name,
        GiftCategory category,
        Integer targetAge,
        boolean isWrapped,
        GiftStatus status,
        Instant createdAt
) {}
