package com.example.santaworkshop.service;

import com.example.santaworkshop.dto.elf.CreateElfRequest;
import com.example.santaworkshop.dto.elf.ElfResponse;
import com.example.santaworkshop.exception.ConflictException;
import com.example.santaworkshop.exception.NotFoundException;
import com.example.santaworkshop.model.Elf;
import com.example.santaworkshop.model.Gift;
import com.example.santaworkshop.model.GiftStatus;
import com.example.santaworkshop.repository.ElfRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class ElfService {

    private final ElfRepository elfRepo;
    private final GiftService giftService;

    public ElfService(ElfRepository elfRepo, GiftService giftService) {
        this.elfRepo = elfRepo;
        this.giftService = giftService;
    }

    public ElfResponse create(CreateElfRequest req) {
        Elf elf = new Elf();
        elf.setName(req.name());
        elf.setSkillLevel(req.skillLevel());
        elfRepo.save(elf);
        return toResponse(elf);
    }

    public List<ElfResponse> list() {
        return elfRepo.findAll().stream()
                .sorted(Comparator.comparing(Elf::getId))
                .map(this::toResponse)
                .toList();
    }

    public ElfResponse getById(Long id) {
        Elf elf = elfRepo.findById(id).orElseThrow(() -> new NotFoundException("Elf not found: " + id));
        return toResponse(elf);
    }

    public void delete(Long id) {
        if (!elfRepo.existsById(id)) {
            throw new NotFoundException("Elf not found: " + id);
        }
        elfRepo.deleteById(id);
    }

    public ElfResponse assignGift(Long elfId, Long giftId) {
        Elf elf = elfRepo.findById(elfId).orElseThrow(() -> new NotFoundException("Elf not found: " + elfId));
        Gift gift = giftService.getGiftEntityOrThrow(giftId);

        if (gift.getStatus() == GiftStatus.DELIVERED) {
            throw new ConflictException("Cannot assign a DELIVERED gift: " + giftId);
        }

        if (!elf.getAssignedGiftIds().contains(giftId)) {
            elf.getAssignedGiftIds().add(giftId);
        }

        elfRepo.save(elf);
        return toResponse(elf);
    }

    private ElfResponse toResponse(Elf e) {
        return new ElfResponse(e.getId(), e.getName(), e.getSkillLevel(), List.copyOf(e.getAssignedGiftIds()));
    }
}
