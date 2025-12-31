package com.example.santaworkshop.repository;

import com.example.santaworkshop.model.Gift;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class GiftRepository {
    private final Map<Long, Gift> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public Gift save(Gift gift) {
        if (gift.getId() == null) {
            gift.setId(seq.incrementAndGet());
        }
        store.put(gift.getId(), gift);
        return gift;
    }

    public Optional<Gift> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Gift> findAll() {
        return new ArrayList<>(store.values());
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public void deleteById(Long id) {
        store.remove(id);
    }

    public void clear() {
        store.clear();
        seq.set(0);
    }
}
