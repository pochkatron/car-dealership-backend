package com.cardealership.unit.domain;

import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserTests {

    @Test
    void constructor() {
        User user = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);

        assertEquals(1L, user.getId());
        assertEquals("Polina", user.getFirstName());
        assertEquals("Bakirova", user.getLastName());
        assertEquals(UserRole.CLIENT, user.getRole());
    }

    @Test
    void setters() {
        User user = new User();

        user.setId(2L);
        user.setFirstName("Alexey");
        user.setLastName("Burov");
        user.setRole(UserRole.MANAGER);

        assertEquals(2L, user.getId());
        assertEquals("Alexey", user.getFirstName());
        assertEquals("Burov", user.getLastName());
        assertEquals(UserRole.MANAGER, user.getRole());
    }
}