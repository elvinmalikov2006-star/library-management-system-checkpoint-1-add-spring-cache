package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.dao.entity.BookEntity;
import com.example.mslibrarymanagementsystem.dao.repository.BookRepository;
import com.example.mslibrarymanagementsystem.dto.BookRequestDto;
import com.example.mslibrarymanagementsystem.dto.BookResponseDto;
import com.example.mslibrarymanagementsystem.exception.BookNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.BookMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.mslibrarymanagementsystem.mapper.BookMapper.mapToBookEntity;
import static com.example.mslibrarymanagementsystem.mapper.BookMapper.mapToBookResponseDto;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private static final String BOOK_NOT_FOUND = "Book not found";

    public void createNewBook(BookRequestDto dto){
        bookRepository.save(mapToBookEntity(dto));
    }

    public BookResponseDto getBookById(Long id){
        var book = bookRepository.findById(id);
        if (book.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return mapToBookResponseDto(book.get());
    }

    public List<BookResponseDto> getAllBooks(){
        List<BookEntity> list = bookRepository.findAll();
        if (list.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return list.stream().map(BookMapper::mapToBookResponseDto)
                .toList();
    }

    public void deleteBookById(Long id){
        bookRepository.deleteById(id);
    }

    public void updateBookById(Long id, BookRequestDto dto){
        var book = bookRepository.findById(id);
        if (book.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        var newBook = book.get();
        newBook.setTitle(dto.getTitle());
        newBook.setDescription(dto.getDescription());
        bookRepository.save(newBook);
    }
}
