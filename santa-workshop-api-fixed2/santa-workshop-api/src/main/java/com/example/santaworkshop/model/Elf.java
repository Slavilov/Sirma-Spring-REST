package com.example.santaworkshop.model;

import java.util.ArrayList;
import java.util.List;

public class Elf {
    private Long id;
    private String name;
    private ElfSkillLevel skillLevel;
    private List<Long> assignedGiftIds = new ArrayList<>();

    public Elf() {}

    public Elf(Long id, String name, ElfSkillLevel skillLevel, List<Long> assignedGiftIds) {
        this.id = id;
        this.name = name;
        this.skillLevel = skillLevel;
        if (assignedGiftIds != null) {
            this.assignedGiftIds = new ArrayList<>(assignedGiftIds);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public ElfSkillLevel getSkillLevel() { return skillLevel; }
    public void setSkillLevel(ElfSkillLevel skillLevel) { this.skillLevel = skillLevel; }

    public List<Long> getAssignedGiftIds() { return assignedGiftIds; }
    public void setAssignedGiftIds(List<Long> assignedGiftIds) {
        this.assignedGiftIds = (assignedGiftIds == null) ? new ArrayList<>() : new ArrayList<>(assignedGiftIds);
    }
}
