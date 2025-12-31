package com.example.santaworkshop.dto.gift;

import com.example.santaworkshop.model.GiftCategory;
import com.example.santaworkshop.model.GiftStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateGiftRequest(
        @NotNull @Size(min = 2, max = 50) String name,
        @NotNull GiftCategory category,
        @Min(0) @Max(99) Integer targetAge,
        @NotNull Boolean isWrapped,
        @NotNull GiftStatus status
) {}
