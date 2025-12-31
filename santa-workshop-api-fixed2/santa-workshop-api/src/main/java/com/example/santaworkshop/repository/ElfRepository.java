package com.example.santaworkshop.repository;

import com.example.santaworkshop.model.Elf;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class ElfRepository {
    private final Map<Long, Elf> store = new ConcurrentHashMap<>();
    private final AtomicLong seq = new AtomicLong(0);

    public Elf save(Elf elf) {
        if (elf.getId() == null) {
            elf.setId(seq.incrementAndGet());
        }
        store.put(elf.getId(), elf);
        return elf;
    }

    public Optional<Elf> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    public List<Elf> findAll() {
        return new ArrayList<>(store.values());
    }

    public boolean existsById(Long id) {
        return store.containsKey(id);
    }

    public void deleteById(Long id) {
        store.remove(id);
    }
}
