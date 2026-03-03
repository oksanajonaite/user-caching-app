package com.example.caching.service;

import com.example.caching.model.User;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserCacheTest {

    @AfterEach
    void cleanup() {
        UserCache.clear();
    }

    @Test
    void test_shouldGetUserFromCache() {
        User initialUser = new User(1L, "Test", "User");
        UserCache.put(initialUser, initialUser.getId());

        User returnedUser = UserCache.get(1L);

        assertEquals(initialUser, returnedUser);
    }

    @Test
    void test_shouldReturnNullWhenUserNotInCache() {
        assertNull(UserCache.get(999L));
    }

    @Test
    void test_shouldPutUserFromCache () {
        User initialUser = new User(1L, "Test", "User");
        UserCache.put(initialUser, initialUser.getId());

        User returnedUser = UserCache.get(1L);

        assertEquals(initialUser. getId(), returnedUser.getId());
        assertEquals(initialUser.getName(), returnedUser.getName());
        assertEquals(initialUser. getLastName(), returnedUser.getLastName());
    }

    @Test
    void test_shouldEvictUserFromCache() {
        User firstInitialUser = new User(1L, "Test1", "User1");
        User secondInitialUser = new User(2L, "Test2", "User2");
        UserCache.put(firstInitialUser, firstInitialUser.getId());
        UserCache.put(secondInitialUser, secondInitialUser.getId());

        UserCache.evict(1L);

        assertNull(UserCache.get(1L));
        assertEquals(secondInitialUser, UserCache.get(2L));
    }

    @Test
    void test_shouldClearCache() {
        User firstInitialUser = new User(1L, "Test1", "User1");
        User secondInitialUser = new User(2L, "Test2", "User2");
        UserCache.put(firstInitialUser, firstInitialUser.getId());
        UserCache.put(secondInitialUser, secondInitialUser.getId());

        UserCache.clear();

        assertNull(UserCache.get(1L));
        assertNull(UserCache.get(2L));
    }
}