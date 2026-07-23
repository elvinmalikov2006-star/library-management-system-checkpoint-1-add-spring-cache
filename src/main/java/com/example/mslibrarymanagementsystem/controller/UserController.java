package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.dto.UserRequestDto;
import com.example.mslibrarymanagementsystem.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewUser(@RequestBody UserRequestDto dto){
        userService.createNewUser(dto);
    }
}
