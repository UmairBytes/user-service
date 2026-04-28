package com.myCompany.user_service.controller;


import com.myCompany.user_service.entity.User;
import com.myCompany.user_service.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService service;

    @PostMapping
    public User create(@RequestBody User user){

        log.info("Create user request received");

        return service.createUser(user);

    }


    @GetMapping
    public List<User> all(){

        log.info("Fetch users request received");

        return service.allUsers();

    }

}
