package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.dto.BookRequestDto;
import com.example.mslibrarymanagementsystem.dto.BookResponseDto;
import com.example.mslibrarymanagementsystem.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@RestController
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewBook(@Valid @RequestBody BookRequestDto dto){
        bookService.createNewBook(dto);
    }

    @GetMapping("/{id}")
    public BookResponseDto getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @GetMapping
    public List<BookResponseDto> getAllBooks(){
        return bookService.getAllBooks();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteBookById(@PathVariable Long id){
        bookService.deleteBookById(id);
    }

    @PutMapping("/{id}")
    public void updateBookById(@PathVariable Long id, @Valid @RequestBody BookRequestDto dto){
        bookService.updateBookById(id, dto);
    }
}
