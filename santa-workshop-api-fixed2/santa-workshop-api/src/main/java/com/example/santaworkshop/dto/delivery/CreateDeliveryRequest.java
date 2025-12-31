package com.example.santaworkshop.dto.delivery;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;

public record CreateDeliveryRequest(
        @NotBlank @Size(min = 5, max = 120) String address,
        @NotBlank @Size(min = 2, max = 80) String recipientName,
        @NotEmpty List<Long> giftIds,
        Instant estimatedArrival
) {}
