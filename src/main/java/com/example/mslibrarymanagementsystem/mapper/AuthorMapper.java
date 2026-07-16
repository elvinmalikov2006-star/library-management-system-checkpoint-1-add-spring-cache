package com.example.mslibrarymanagementsystem.mapper;

import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity;
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto;
import com.example.mslibrarymanagementsystem.dto.AuthorResponseDto;

public class AuthorMapper {

    public static AuthorEntity mapToAuthorEntity(AuthorRequestDto dto){
        return AuthorEntity.builder()
                .fullName(dto.getFullName())
                .build();
    }

    public static AuthorResponseDto mapToAuthorResponseDto(AuthorEntity entity){
        return AuthorResponseDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .build();
    }
}
