package com.example.mslibrarymanagementsystem.auth;

import com.example.mslibrarymanagementsystem.dao.entity.UserEntity;
import com.example.mslibrarymanagementsystem.dao.repository.UserRepository;
import com.example.mslibrarymanagementsystem.dto.JwtResponseDto;
import com.example.mslibrarymanagementsystem.dto.LoginRequestDto;
import com.example.mslibrarymanagementsystem.dto.UserRequestDto;
import com.example.mslibrarymanagementsystem.exception.BadCredentialsException;
import com.example.mslibrarymanagementsystem.exception.UserAlreadyExistsException;
import com.example.mslibrarymanagementsystem.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.example.mslibrarymanagementsystem.enums.Role.USER;
import static com.example.mslibrarymanagementsystem.mapper.UserMapper.mapToUserEntity;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final String INVALID_EMAIL_OR_PASSWORD = "Invalid email or password";

    public void register(UserRequestDto dto){
        if (userRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("Email already exists");
        }
        UserEntity user = mapToUserEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(USER);
        userRepository.save(user);
    }

    public JwtResponseDto login(LoginRequestDto dto){
        UserEntity user = userRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new BadCredentialsException(INVALID_EMAIL_OR_PASSWORD));
        if (!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
            throw new BadCredentialsException(INVALID_EMAIL_OR_PASSWORD);
        }
        String token = jwtService.generateToken(user);
        return JwtResponseDto.builder()
                .token(token)
                .build();
    }
}
