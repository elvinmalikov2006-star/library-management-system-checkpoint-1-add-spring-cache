package com.example.mslibrarymanagementsystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AuthorRequestDto {
    @NotBlank(message = "Author name cannot be blank")
    @Size(min = 2, max = 50, message = "Author name must be between 2 and 50 characters")
    private String fullName;
}
