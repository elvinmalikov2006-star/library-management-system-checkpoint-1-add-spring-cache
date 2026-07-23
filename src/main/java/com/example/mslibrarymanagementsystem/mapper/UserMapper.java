package com.example.mslibrarymanagementsystem.mapper;

import com.example.mslibrarymanagementsystem.dao.entity.UserEntity;
import com.example.mslibrarymanagementsystem.dto.UserRequestDto;

import static com.example.mslibrarymanagementsystem.enums.Role.USER;

public class UserMapper {

    public static UserEntity mapToUserEntity(UserRequestDto dto){
        return UserEntity.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .role(USER)
                .build();
    }
}
