package com.example.santaworkshop.service;

import com.example.santaworkshop.dto.delivery.CreateDeliveryRequest;
import com.example.santaworkshop.dto.delivery.DeliveryResponse;
import com.example.santaworkshop.dto.delivery.UpdateDeliveryStatusRequest;
import com.example.santaworkshop.exception.ConflictException;
import com.example.santaworkshop.exception.NotFoundException;
import com.example.santaworkshop.model.Delivery;
import com.example.santaworkshop.model.DeliveryStatus;
import com.example.santaworkshop.model.Gift;
import com.example.santaworkshop.model.GiftStatus;
import com.example.santaworkshop.repository.DeliveryRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class DeliveryService {

    private final DeliveryRepository deliveryRepo;
    private final GiftService giftService;

    public DeliveryService(DeliveryRepository deliveryRepo, GiftService giftService) {
        this.deliveryRepo = deliveryRepo;
        this.giftService = giftService;
    }

    public DeliveryResponse create(CreateDeliveryRequest req) {
        // validate gifts exist and are READY or LOADED
        List<Long> giftIds = req.giftIds();
        if (giftIds == null || giftIds.isEmpty()) {
            throw new ConflictException("giftIds must contain at least 1 gift id");
        }

        List<Gift> gifts = new ArrayList<>();
        for (Long id : giftIds) {
            Gift g = giftService.getGiftEntityOrThrow(id);
            if (g.getStatus() == GiftStatus.PENDING || g.getStatus() == GiftStatus.DELIVERED) {
                throw new ConflictException("Gift " + id + " must be READY or LOADED to create a delivery. Current: " + g.getStatus());
            }
            gifts.add(g);
        }

        // set gifts to LOADED
        for (Gift g : gifts) {
            g.setStatus(GiftStatus.LOADED);
            giftService.saveGiftEntity(g);
        }

        Delivery d = new Delivery();
        d.setAddress(req.address());
        d.setRecipientName(req.recipientName());
        d.setGiftIds(List.copyOf(giftIds));
        d.setDeliveryStatus(DeliveryStatus.PLANNED);
        d.setEstimatedArrival(req.estimatedArrival());

        deliveryRepo.save(d);
        return toResponse(d);
    }

    public List<DeliveryResponse> list(DeliveryStatus status, String recipientNameContains) {
        String q = (recipientNameContains == null) ? null : recipientNameContains.toLowerCase(Locale.ROOT);

        return deliveryRepo.findAll().stream()
                .filter(d -> status == null || d.getDeliveryStatus() == status)
                .filter(d -> q == null || q.isBlank() || (d.getRecipientName() != null && d.getRecipientName().toLowerCase(Locale.ROOT).contains(q)))
                .sorted(Comparator.comparing(Delivery::getId))
                .map(this::toResponse)
                .toList();
    }

    public DeliveryResponse updateStatus(Long id, UpdateDeliveryStatusRequest req) {
        Delivery d = deliveryRepo.findById(id).orElseThrow(() -> new NotFoundException("Delivery not found: " + id));
        DeliveryStatus current = d.getDeliveryStatus();
        DeliveryStatus next = req.deliveryStatus();

        if (!isAllowedTransition(current, next)) {
            throw new ConflictException("Invalid delivery status transition: " + current + " -> " + next);
        }

        d.setDeliveryStatus(next);
        deliveryRepo.save(d);

        // if delivered => all gifts become DELIVERED
        if (next == DeliveryStatus.DELIVERED) {
            for (Long giftId : d.getGiftIds()) {
                Gift g = giftService.getGiftEntityOrThrow(giftId);
                g.setStatus(GiftStatus.DELIVERED);
                giftService.saveGiftEntity(g);
            }
        }

        return toResponse(d);
    }

    public Map<String, Long> countByStatus() {
        return deliveryRepo.findAll().stream()
                .collect(Collectors.groupingBy(d -> d.getDeliveryStatus().name(), Collectors.counting()));
    }

    private boolean isAllowedTransition(DeliveryStatus from, DeliveryStatus to) {
        if (from == to) return true;
        return switch (from) {
            case PLANNED -> (to == DeliveryStatus.IN_TRANSIT || to == DeliveryStatus.FAILED);
            case IN_TRANSIT -> (to == DeliveryStatus.DELIVERED || to == DeliveryStatus.FAILED);
            case DELIVERED -> false;
            case FAILED -> false;
        };
    }

    private DeliveryResponse toResponse(Delivery d) {
        return new DeliveryResponse(
                d.getId(),
                d.getAddress(),
                d.getRecipientName(),
                List.copyOf(d.getGiftIds()),
                d.getDeliveryStatus(),
                d.getEstimatedArrival()
        );
    }
}
