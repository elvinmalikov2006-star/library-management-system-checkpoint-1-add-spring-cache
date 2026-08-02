package com.example.mslibrarymanagementsystem.mapper;

import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity;
import com.example.mslibrarymanagementsystem.dao.entity.BookEntity;
import com.example.mslibrarymanagementsystem.dto.BookRequestDto;
import com.example.mslibrarymanagementsystem.dto.BookResponseDto;
import com.example.mslibrarymanagementsystem.dto.CreateBookAndAuthorRequestDto;

public class BookMapper {

    public static BookEntity mapToBookEntity(BookRequestDto dto){
        return BookEntity.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .author(AuthorEntity.builder()
                        .id(dto.getAuthorId())
                        .build())
                .build();
    }

    public static BookResponseDto mapToBookResponseDto(BookEntity entity){
        return BookResponseDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .authorName(entity.getAuthor().getFullName())
                .build();
    }

    public static BookEntity mapToBook(CreateBookAndAuthorRequestDto dto, AuthorEntity author){
        return BookEntity.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .author(author)
                .build();
    }
}
