package com.example.mslibrarymanagementsystem.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MemberResponseDto {
    private Long id;
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
}
