package com.example.santaworkshop.model;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Delivery {
    private Long id;
    private String address;
    private String recipientName;
    private List<Long> giftIds = new ArrayList<>();
    private DeliveryStatus deliveryStatus;
    private Instant estimatedArrival; // optional

    public Delivery() {}

    public Delivery(Long id, String address, String recipientName, List<Long> giftIds, DeliveryStatus deliveryStatus, Instant estimatedArrival) {
        this.id = id;
        this.address = address;
        this.recipientName = recipientName;
        if (giftIds != null) {
            this.giftIds = new ArrayList<>(giftIds);
        }
        this.deliveryStatus = deliveryStatus;
        this.estimatedArrival = estimatedArrival;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getRecipientName() { return recipientName; }
    public void setRecipientName(String recipientName) { this.recipientName = recipientName; }

    public List<Long> getGiftIds() { return giftIds; }
    public void setGiftIds(List<Long> giftIds) {
        this.giftIds = (giftIds == null) ? new ArrayList<>() : new ArrayList<>(giftIds);
    }

    public DeliveryStatus getDeliveryStatus() { return deliveryStatus; }
    public void setDeliveryStatus(DeliveryStatus deliveryStatus) { this.deliveryStatus = deliveryStatus; }

    public Instant getEstimatedArrival() { return estimatedArrival; }
    public void setEstimatedArrival(Instant estimatedArrival) { this.estimatedArrival = estimatedArrival; }
}
