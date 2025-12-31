package com.example.santaworkshop.controller;

import com.example.santaworkshop.dto.PageResponse;
import com.example.santaworkshop.dto.gift.CreateGiftRequest;
import com.example.santaworkshop.dto.gift.GiftResponse;
import com.example.santaworkshop.dto.gift.UpdateGiftRequest;
import com.example.santaworkshop.model.GiftCategory;
import com.example.santaworkshop.model.GiftStatus;
import com.example.santaworkshop.service.GiftService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/gifts")
public class GiftController {

    private final GiftService giftService;

    public GiftController(GiftService giftService) {
        this.giftService = giftService;
    }

    @PostMapping
    public ResponseEntity<GiftResponse> create(@RequestBody @Valid CreateGiftRequest req) {
        GiftResponse created = giftService.create(req);
        return ResponseEntity.created(URI.create("/api/gifts/" + created.id())).body(created);
    }

    @GetMapping
    public PageResponse<GiftResponse> list(
            @RequestParam(name = "status", required = false) GiftStatus status,
            @RequestParam(name = "category", required = false) GiftCategory category,
            @RequestParam(name = "wrapped", required = false) Boolean wrapped,
            @RequestParam(name = "page", required = false) Integer page,
            @RequestParam(name = "size", required = false) Integer size,
            @RequestParam(name = "sort", required = false) String sort
    ) {
        return giftService.list(status, category, wrapped, page, size, sort);
    }

    @GetMapping("/{id}")
    public GiftResponse getById(@PathVariable("id") Long id) {
        return giftService.getById(id);
    }

    @PutMapping("/{id}")
    public GiftResponse update(@PathVariable("id") Long id, @RequestBody @Valid UpdateGiftRequest req) {
        return giftService.update(id, req);
    }

    @PatchMapping("/{id}/wrap")
    public GiftResponse wrap(@PathVariable("id") Long id) {
        return giftService.wrap(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {
        giftService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Bonus: /api/gifts/search?query=...
    @GetMapping("/search")
    public List<GiftResponse> search(@RequestParam(name = "query") String query) {
        return giftService.searchByName(query);
    }
}
