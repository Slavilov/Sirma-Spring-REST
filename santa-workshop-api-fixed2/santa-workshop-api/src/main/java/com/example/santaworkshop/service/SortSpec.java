package com.example.santaworkshop.service;

public record SortSpec(String field, boolean ascending) {
    public static SortSpec defaultSpec() {
        return new SortSpec("createdAt", false); // default: createdAt desc
    }
}
