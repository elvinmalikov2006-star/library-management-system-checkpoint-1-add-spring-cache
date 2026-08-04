package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto;
import com.example.mslibrarymanagementsystem.dto.AuthorResponseDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.AuthorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Author Controller", description = "Author Management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @Operation(summary = "create author")
    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewAuthor(@Valid @RequestBody AuthorRequestDto dto){
        authorService.createNewAuthor(dto);
    }

    @Operation(summary = "get author by id")
    @GetMapping("/{id}")
    public AuthorResponseDto getAuthorById(@PathVariable Long id){
        return authorService.getAuthorById(id);
    }

    @Operation(summary = "get all authors")
    @GetMapping
    public PageResponse<AuthorResponseDto> getAllAuthors(PageCriteria criteria) {
        return authorService.getAllAuthors(criteria);
    }

    @Operation(summary = "delete author")
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteAuthorById(@PathVariable Long id){
        authorService.deleteAuthorById(id);
    }

    @Operation(summary = "update author")
    @PutMapping({"/{id}"})
    public void updateAuthorById(@PathVariable Long id, @Valid @RequestBody AuthorRequestDto dto){
        authorService.updateAuthorById(id, dto);
    }
}
