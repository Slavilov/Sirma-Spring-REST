package com.example.santaworkshop.controller;

import com.example.santaworkshop.dto.delivery.CreateDeliveryRequest;
import com.example.santaworkshop.dto.delivery.DeliveryResponse;
import com.example.santaworkshop.dto.delivery.UpdateDeliveryStatusRequest;
import com.example.santaworkshop.model.DeliveryStatus;
import com.example.santaworkshop.service.DeliveryService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping
    public ResponseEntity<DeliveryResponse> create(@RequestBody @Valid CreateDeliveryRequest req) {
        DeliveryResponse created = deliveryService.create(req);
        return ResponseEntity.created(URI.create("/api/deliveries/" + created.id())).body(created);
    }

    @GetMapping
    public List<DeliveryResponse> list(
            @RequestParam(name = "status", required = false) DeliveryStatus status,
            @RequestParam(required = false, name = "recipientName") String recipientName
    ) {
        return deliveryService.list(status, recipientName);
    }

    @PatchMapping("/{id}/status")
    public DeliveryResponse updateStatus(@PathVariable("id") Long id, @RequestBody @Valid UpdateDeliveryStatusRequest req) {
        return deliveryService.updateStatus(id, req);
    }
}
