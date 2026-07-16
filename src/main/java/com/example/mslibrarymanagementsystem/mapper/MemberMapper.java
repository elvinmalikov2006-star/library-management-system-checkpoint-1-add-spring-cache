package com.example.mslibrarymanagementsystem.mapper;

import com.example.mslibrarymanagementsystem.dao.entity.MemberEntity;
import com.example.mslibrarymanagementsystem.dto.MemberRequestDto;
import com.example.mslibrarymanagementsystem.dto.MemberResponseDto;

public class MemberMapper {

    public static MemberEntity mapToMemberEntity(MemberRequestDto dto){
        return MemberEntity.builder()
                .name(dto.getName())
                .surname(dto.getSurname())
                .email(dto.getEmail())
                .phoneNumber(dto.getPhoneNumber())
                .build();
    }

    public static MemberResponseDto mapToMemberResponseDto(MemberEntity entity){
        return MemberResponseDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .surname(entity.getSurname())
                .email(entity.getEmail())
                .phoneNumber(entity.getPhoneNumber())
                .build();
    }
}
