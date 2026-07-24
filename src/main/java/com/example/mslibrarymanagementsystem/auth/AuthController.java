package com.example.mslibrarymanagementsystem.auth;

import com.example.mslibrarymanagementsystem.dto.JwtResponseDto;
import com.example.mslibrarymanagementsystem.dto.LoginRequestDto;
import com.example.mslibrarymanagementsystem.dto.UserRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(CREATED)
    public void register(@RequestBody UserRequestDto dto){
        authService.register(dto);
    }

    @PostMapping("/login")
    public JwtResponseDto login(@RequestBody LoginRequestDto dto){
        return authService.login(dto);
    }
}
