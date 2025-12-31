package com.example.santaworkshop.controller;

import com.example.santaworkshop.dto.elf.CreateElfRequest;
import com.example.santaworkshop.dto.elf.ElfResponse;
import com.example.santaworkshop.service.ElfService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/elves")
public class ElfController {

    private final ElfService elfService;

    public ElfController(ElfService elfService) {
        this.elfService = elfService;
    }

    @PostMapping
    public ResponseEntity<ElfResponse> create(@RequestBody @Valid CreateElfRequest req) {
        ElfResponse created = elfService.create(req);
        return ResponseEntity.created(URI.create("/api/elves/" + created.id())).body(created);
    }

    @GetMapping
    public List<ElfResponse> list() {
        return elfService.list();
    }

    @GetMapping("/{id}")
    public ElfResponse getById(@PathVariable("id") Long id) {
        return elfService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        elfService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{elfId}/assign/{giftId}")
    public ElfResponse assign(@PathVariable("elfId") Long elfId, @PathVariable("giftId") Long giftId) {
        return elfService.assignGift(elfId, giftId);
    }
}
