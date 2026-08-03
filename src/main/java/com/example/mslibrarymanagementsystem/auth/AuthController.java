package com.example.mslibrarymanagementsystem.auth;

import com.example.mslibrarymanagementsystem.dto.JwtResponseDto;
import com.example.mslibrarymanagementsystem.dto.LoginRequestDto;
import com.example.mslibrarymanagementsystem.dto.UserRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;

@Tag(name = "Authentication", description = "Authentication APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "Register new user")
    @PostMapping("/register")
    @ResponseStatus(CREATED)
    public void register(@Valid @RequestBody UserRequestDto dto){
        authService.register(dto);
    }

    @Operation(summary = "Login user")
    @PostMapping("/login")
    public JwtResponseDto login(@Valid @RequestBody LoginRequestDto dto){
        return authService.login(dto);
    }
}
