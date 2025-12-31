package com.example.santaworkshop.service;

import com.example.santaworkshop.exception.BadRequestException;

import java.util.Set;

public final class SortParser {
    private SortParser() {}

    /**
     * Supports:
     *  - sort=name
     *  - sort=-createdAt
     *  - sort=name,asc
     *  - sort=createdAt,desc
     */
    public static SortSpec parse(String sort, Set<String> allowedFields) {
        if (sort == null || sort.isBlank()) return SortSpec.defaultSpec();

        String s = sort.trim();
        boolean asc = true;

        if (s.startsWith("-")) {
            asc = false;
            s = s.substring(1);
        }

        if (s.contains(",")) {
            String[] parts = s.split(",", 2);
            s = parts[0].trim();
            String dir = parts[1].trim().toLowerCase();
            asc = switch (dir) {
                case "asc" -> true;
                case "desc" -> false;
                default -> throw new BadRequestException("Invalid sort direction: " + dir);
            };
        }

        if (!allowedFields.contains(s)) {
            throw new BadRequestException("Invalid sort field: " + s + ". Allowed: " + allowedFields);
        }

        return new SortSpec(s, asc);
    }
}
