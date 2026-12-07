package com.cardealership.unit.domain;


import com.cardealership.domain.part.Part;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PartTests {

    @Test
    void constructor() {
        Part part = new Part(1L, "Wheel", new BigDecimal("1000"), Set.of(1L));

        assertEquals(1L, part.getId());
        assertEquals("Wheel", part.getName());
        assertEquals(new BigDecimal("1000"), part.getPrice());
        assertEquals(1, part.getCompatibleCarModelIds().size());
    }

    @Test
    void setters() {
        Part part = new Part();

        part.setId(2L);
        part.setName("Engine");

        assertEquals(2L, part.getId());
        assertEquals("Engine", part.getName());
    }
}