package com.example.santaworkshop.dto.elf;

import com.example.santaworkshop.model.ElfSkillLevel;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateElfRequest(
        @NotNull @Size(min = 2, max = 40) String name,
        @NotNull ElfSkillLevel skillLevel
) {}
