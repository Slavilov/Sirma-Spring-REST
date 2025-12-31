package com.example.santaworkshop.service;

import com.example.santaworkshop.dto.PageResponse;
import com.example.santaworkshop.dto.gift.CreateGiftRequest;
import com.example.santaworkshop.dto.gift.GiftResponse;
import com.example.santaworkshop.dto.gift.UpdateGiftRequest;
import com.example.santaworkshop.exception.NotFoundException;
import com.example.santaworkshop.model.Gift;
import com.example.santaworkshop.model.GiftCategory;
import com.example.santaworkshop.model.GiftStatus;
import com.example.santaworkshop.repository.GiftRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GiftService {

    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("createdAt", "name");

    private final GiftRepository repo;

    public GiftService(GiftRepository repo) {
        this.repo = repo;
    }

    public GiftResponse create(CreateGiftRequest req) {
        Gift gift = new Gift();
        gift.setName(req.name());
        gift.setCategory(req.category());
        gift.setTargetAge(req.targetAge());
        gift.setWrapped(req.isWrapped() != null && req.isWrapped());
        gift.setStatus(req.status() != null ? req.status() : GiftStatus.PENDING);
        gift.setCreatedAt(Instant.now());

        repo.save(gift);
        return toResponse(gift);
    }

    public GiftResponse getById(Long id) {
        Gift gift = repo.findById(id).orElseThrow(() -> new NotFoundException("Gift not found: " + id));
        return toResponse(gift);
    }

    public GiftResponse update(Long id, UpdateGiftRequest req) {
        Gift gift = repo.findById(id).orElseThrow(() -> new NotFoundException("Gift not found: " + id));

        gift.setName(req.name());
        gift.setCategory(req.category());
        gift.setTargetAge(req.targetAge());
        gift.setWrapped(req.isWrapped());
        gift.setStatus(req.status());

        repo.save(gift);
        return toResponse(gift);
    }

    public GiftResponse wrap(Long id) {
        Gift gift = repo.findById(id).orElseThrow(() -> new NotFoundException("Gift not found: " + id));
        gift.setWrapped(true);
        repo.save(gift);
        return toResponse(gift);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Gift not found: " + id);
        }
        repo.deleteById(id);
    }

    public PageResponse<GiftResponse> list(
            GiftStatus status,
            GiftCategory category,
            Boolean wrapped,
            Integer page,
            Integer size,
            String sort
    ) {
        int p = (page == null || page < 0) ? 0 : page;
        int s = (size == null || size <= 0) ? 20 : Math.min(size, 100);

        SortSpec sortSpec = SortParser.parse(sort, ALLOWED_SORT_FIELDS);

        List<Gift> all = repo.findAll();

        // filters
        List<Gift> filtered = all.stream()
                .filter(g -> status == null || g.getStatus() == status)
                .filter(g -> category == null || g.getCategory() == category)
                .filter(g -> wrapped == null || g.isWrapped() == wrapped)
                .collect(Collectors.toList());

        // sort
        Comparator<Gift> comparator = switch (sortSpec.field()) {
            case "name" -> Comparator.comparing(g -> Optional.ofNullable(g.getName()).orElse(""), String.CASE_INSENSITIVE_ORDER);
            case "createdAt" -> Comparator.comparing(Gift::getCreatedAt, Comparator.nullsLast(Comparator.naturalOrder()));
            default -> Comparator.comparing(Gift::getId);
        };
        if (!sortSpec.ascending()) comparator = comparator.reversed();

        filtered.sort(comparator);

        long total = filtered.size();
        int totalPages = (int) Math.ceil(total / (double) s);

        int from = Math.min(p * s, filtered.size());
        int to = Math.min(from + s, filtered.size());
        List<GiftResponse> items = filtered.subList(from, to).stream().map(this::toResponse).toList();

        return new PageResponse<>(items, p, s, total, totalPages);
    }

    public List<GiftResponse> searchByName(String query) {
        if (query == null || query.isBlank()) return List.of();
        String q = query.toLowerCase(Locale.ROOT);
        return repo.findAll().stream()
                .filter(g -> g.getName() != null && g.getName().toLowerCase(Locale.ROOT).contains(q))
                .sorted(Comparator.comparing(Gift::getCreatedAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    // Used by DeliveryService
    public Gift getGiftEntityOrThrow(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Gift not found: " + id));
    }

    public void saveGiftEntity(Gift gift) {
        repo.save(gift);
    }

    public Map<String, Long> countByStatus() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(g -> g.getStatus().name(), Collectors.counting()));
    }

    private GiftResponse toResponse(Gift g) {
        return new GiftResponse(
                g.getId(),
                g.getName(),
                g.getCategory(),
                g.getTargetAge(),
                g.isWrapped(),
                g.getStatus(),
                g.getCreatedAt()
        );
    }
}
