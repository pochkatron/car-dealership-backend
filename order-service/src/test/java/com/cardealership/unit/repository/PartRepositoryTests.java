package com.cardealership.unit.repository;


import com.cardealership.domain.part.Part;
import com.cardealership.repository.PartRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PartRepositoryTests {

    @Test
    void save() {
        PartRepository repository = new PartRepository();

        Part part = new Part(1L, "Wheel", new BigDecimal("1000"), Set.of(1L));

        Part saved = repository.save(part);

        assertEquals(part, saved);
    }

    @Test
    void findById() {
        PartRepository repository = new PartRepository();

        Part part = new Part(1L, "Wheel", new BigDecimal("1000"), Set.of(1L));
        repository.save(part);

        assertTrue(repository.findById(1L).isPresent());
    }

    @Test
    void findAll() {
        PartRepository repository = new PartRepository();

        repository.save(new Part(1L, "Wheel", new BigDecimal("1000"), Set.of(1L)));

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void delete() {
        PartRepository repository = new PartRepository();

        repository.save(new Part(1L, "Wheel", new BigDecimal("1000"), Set.of(1L)));
        repository.delete(1L);

        assertTrue(repository.findById(1L).isEmpty());
    }
}