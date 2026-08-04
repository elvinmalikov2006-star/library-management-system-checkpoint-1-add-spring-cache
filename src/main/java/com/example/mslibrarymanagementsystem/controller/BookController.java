package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.BookRequestDto;
import com.example.mslibrarymanagementsystem.dto.BookResponseDto;
import com.example.mslibrarymanagementsystem.dto.CreateBookAndAuthorRequestDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Book Controller", description = "Book Management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    @Operation(summary = "create book")
    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewBook(@Valid @RequestBody BookRequestDto dto){
        bookService.createNewBook(dto);
    }

    @Operation(summary = "get book by id")
    @GetMapping("/{id}")
    public BookResponseDto getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @Operation(summary = "get all books")
    @GetMapping
    public PageResponse<BookResponseDto> getAllBooks(PageCriteria criteria) {
        return bookService.getAllBooks(criteria);
    }

    @Operation(summary = "delete book")
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteBookById(@PathVariable Long id){
        bookService.deleteBookById(id);
    }

    @Operation(summary = "update book")
    @PutMapping("/{id}")
    public void updateBookById(@PathVariable Long id, @Valid @RequestBody BookRequestDto dto){
        bookService.updateBookById(id, dto);
    }

    @Operation(summary = "search books by title")
    @GetMapping("/title")
    public List<BookResponseDto> searchBooksByTitle(@RequestParam String title){
        return bookService.searchBooksByTitle(title);
    }

    @Operation(summary = "search books by author name")
    @GetMapping("/author")
    public List<BookResponseDto> searchBooksByAuthorName(@RequestParam String name){
        return bookService.searchBooksByAuthorName(name);
    }

    @Operation(summary = "search books")
    @GetMapping("/search")
    public List<BookResponseDto> searchBooks(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author) {

        return bookService.searchBooks(title, author);
    }

    @Operation(summary = "create book and author")
    @PostMapping("/with-author")
    @ResponseStatus(CREATED)
    public void createBookAndAuthor(@Valid @RequestBody CreateBookAndAuthorRequestDto dto){
        bookService.createBookAndAuthor(dto);
    }
}
