package com.example.caching.service;

import com.example.caching.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class UserCache {

    private static final Map<Long, User> CACHE = new ConcurrentHashMap<>();

    //get(istraukti is cacho), put/add(ideti i cache), evict(isiminti/istrinti), deleteAll/clear

    public static User get(final Long id) {
        return CACHE.get(id);
    }

    public static void put(final User user, final Long id) {
            CACHE.put(id, user);
    }

    public static void evict(final Long id) {
        CACHE.remove(id);
    }

    public static void clear() {
        CACHE.clear();
    }

}
