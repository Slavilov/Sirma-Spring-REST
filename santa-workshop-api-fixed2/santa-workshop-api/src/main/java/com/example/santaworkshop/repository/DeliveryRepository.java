package com.example.santaworkshop.repository;

import com.example.santaworkshop.model.Delivery;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class DeliveryRepository {
    private final Map<Long, Delivery> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public Delivery save(Delivery delivery) {
        if (delivery.getId() == null) {
            delivery.setId(seq.incrementAndGet());
        }
        store.put(delivery.getId(), delivery);
        return delivery;
    }

    public Optional<Delivery> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Delivery> findAll() {
        return new ArrayList<>(store.values());
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }
}
