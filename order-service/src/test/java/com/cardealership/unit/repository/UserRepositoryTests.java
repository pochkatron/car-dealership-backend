package com.cardealership.unit.repository;


import com.cardealership.domain.user.User;
import com.cardealership.domain.user.UserRole;
import com.cardealership.repository.UserRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class UserRepositoryTests {

    @Test
    void save() {
        UserRepository repository = new UserRepository();

        User user = new User(1L, "Polina", "Bakirova", UserRole.CLIENT);

        User saved = repository.save(user);

        assertEquals(user, saved);
    }

    @Test
    void findById() {
        UserRepository repository = new UserRepository();

        repository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        assertTrue(repository.findById(1L).isPresent());
    }

    @Test
    void findAll() {
        UserRepository repository = new UserRepository();

        repository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));

        assertEquals(1, repository.findAll().size());
    }

    @Test
    void findManagers() {
        UserRepository repository = new UserRepository();

        repository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        repository.save(new User(2L, "Alexey", "Burov", UserRole.MANAGER));

        List<User> managers = repository.findManagers();

        assertEquals(1, managers.size());
        assertEquals(UserRole.MANAGER, managers.get(0).getRole());
    }

    @Test
    void delete() {
        UserRepository repository = new UserRepository();

        repository.save(new User(1L, "Polina", "Bakirova", UserRole.CLIENT));
        repository.delete(1L);

        assertTrue(repository.findById(1L).isEmpty());
    }
}