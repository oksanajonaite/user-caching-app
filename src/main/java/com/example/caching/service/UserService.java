package com.example.caching.service;

import com.example.caching.model.User;
import com.example.caching.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(String name, String lastName) {
        User savedUser = userRepository.save(new User(null, name, lastName));
        UserCache.put(savedUser, savedUser.getId());
        return savedUser;
    }

    //TODO:Testai cachui ir sitam metodui
    public User getUser(final Long id) {
        //1.patikrinti cache
        User userFromCache = UserCache.get(id);
        if (userFromCache != null) {
            System.out.println("Loaded user from Cache with id: " + id);
            return userFromCache;
        }
        //2.kreiptis i duombaze jeigu reikia
        User userFromDB = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        System.out.println("User saved to DB with ID: " + id);
        //3.ideti i cache jeigu reikia
        UserCache.put(userFromDB, userFromDB.getId());

        return userFromDB;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
        UserCache.evict(id);
        System.out.println("Deleted user from Cache with ID: " + id);
    }

    public void clearAllUsers() {
        userRepository.deleteAll();
        UserCache.clear();
        System.out.println("Deleted all users");
    }
}

