package com.example.mslibrarymanagementsystem.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MemberRequestDto {
    private String name;
    private String surname;
    private String email;
    private String phoneNumber;
}
