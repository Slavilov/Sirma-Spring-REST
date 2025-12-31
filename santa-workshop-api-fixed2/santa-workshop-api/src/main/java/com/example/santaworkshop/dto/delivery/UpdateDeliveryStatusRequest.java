package com.example.santaworkshop.dto.delivery;

import com.example.santaworkshop.model.DeliveryStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateDeliveryStatusRequest(
        @NotNull DeliveryStatus deliveryStatus
) {}
