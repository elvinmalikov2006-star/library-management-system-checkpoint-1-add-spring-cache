package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.dao.entity.UserEntity;
import com.example.mslibrarymanagementsystem.dao.repository.UserRepository;
import com.example.mslibrarymanagementsystem.dto.UserRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import static com.example.mslibrarymanagementsystem.mapper.UserMapper.mapToUserEntity;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public void createNewUser(UserRequestDto dto){
        UserEntity user = mapToUserEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);
    }
}
