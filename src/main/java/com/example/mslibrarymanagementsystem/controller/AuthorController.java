package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto;
import com.example.mslibrarymanagementsystem.dto.AuthorResponseDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.AuthorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequiredArgsConstructor
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewAuthor(@Valid @RequestBody AuthorRequestDto dto){
        authorService.createNewAuthor(dto);
    }

    @GetMapping("/{id}")
    public AuthorResponseDto getAuthorById(@PathVariable Long id){
        return authorService.getAuthorById(id);
    }

    @GetMapping
    public PageResponse<AuthorResponseDto> getAllAuthors(PageCriteria criteria) {
        return authorService.getAllAuthors(criteria);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteAuthorById(@PathVariable Long id){
        authorService.deleteAuthorById(id);
    }

    @PutMapping({"/{id}"})
    public void updateAuthorById(@PathVariable Long id, @Valid @RequestBody AuthorRequestDto dto){
        authorService.updateAuthorById(id, dto);
    }
}
