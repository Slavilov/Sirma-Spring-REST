package com.example.santaworkshop.model;

import java.time.Instant;

public class Gift {
    private Long id;
    private String name;
    private GiftCategory category;
    private Integer targetAge;
    private boolean wrapped;
    private GiftStatus status;
    private Instant createdAt;

    public Gift() {}

    public Gift(Long id, String name, GiftCategory category, Integer targetAge, boolean wrapped, GiftStatus status, Instant createdAt) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.targetAge = targetAge;
        this.wrapped = wrapped;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public GiftCategory getCategory() { return category; }
    public void setCategory(GiftCategory category) { this.category = category; }

    public Integer getTargetAge() { return targetAge; }
    public void setTargetAge(Integer targetAge) { this.targetAge = targetAge; }

    public boolean isWrapped() { return wrapped; }
    public void setWrapped(boolean wrapped) { this.wrapped = wrapped; }

    public GiftStatus getStatus() { return status; }
    public void setStatus(GiftStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
