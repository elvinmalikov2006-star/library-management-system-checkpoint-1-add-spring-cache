package com.example.mslibrarymanagementsystem.mapper;

import com.example.mslibrarymanagementsystem.dao.entity.CategoryEntity;
import com.example.mslibrarymanagementsystem.dto.CategoryRequestDto;
import com.example.mslibrarymanagementsystem.dto.CategoryResponseDto;

public class CategoryMapper {

    public static CategoryEntity mapToCategoryEntity(CategoryRequestDto dto){
        return CategoryEntity.builder()
                .name(dto.getName())
                .build();
    }

    public static CategoryResponseDto mapToCategoryResponseDto(CategoryEntity entity){
        return CategoryResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .build();
    }
}
