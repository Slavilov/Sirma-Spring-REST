package com.example.santaworkshop.dto.elf;

import com.example.santaworkshop.model.ElfSkillLevel;

import java.util.List;

public record ElfResponse(
        Long id,
        String name,
        ElfSkillLevel skillLevel,
        List<Long> assignedGiftIds
) {}
