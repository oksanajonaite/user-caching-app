package com.example.caching.controller;

import com.example.caching.dto.RequestCountryDTO;
import com.example.caching.model.Country;
import com.example.caching.model.User;
import com.example.caching.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public User create(@RequestBody final User user) {
        return userService.createUser(user.getName(), user.getLastName());
    }

    @GetMapping("/{id}")
    public User get(@PathVariable final Long id){
        return userService.getUser(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable final Long id){
       userService.deleteUser(id);
    }

    @DeleteMapping("/all")
    public void clearAll(){
        userService.clearAllUsers();
    }
}
