package com.example.mslibrarymanagementsystem.dto;

import com.example.mslibrarymanagementsystem.enums.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserRequestDto {
    private String username;
    private String email;
    private String password;
    private Role role;
}
