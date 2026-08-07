package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dao.entity.BookEntity;
import com.example.mslibrarymanagementsystem.dao.repository.AuthorRepository;
import com.example.mslibrarymanagementsystem.dao.repository.BookRepository;
import com.example.mslibrarymanagementsystem.dto.BookRequestDto;
import com.example.mslibrarymanagementsystem.dto.BookResponseDto;
import com.example.mslibrarymanagementsystem.dto.CreateBookAndAuthorRequestDto;
import com.example.mslibrarymanagementsystem.exception.AuthorNotFoundException;
import com.example.mslibrarymanagementsystem.exception.BookNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.BookMapper;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.mslibrarymanagementsystem.mapper.AuthorMapper.mapToAuthor;
import static com.example.mslibrarymanagementsystem.mapper.BookMapper.*;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private static final String BOOK_NOT_FOUND = "Book not found";

    public void createNewBook(BookRequestDto dto){
        var authorId = authorRepository.findById(dto.getAuthorId());
        if (authorId.isEmpty()){
            throw new AuthorNotFoundException("Author not found");
        }
        bookRepository.save(mapToBookEntity(dto));
    }

    @Cacheable("books")
    public BookResponseDto getBookById(Long id){
        var book = bookRepository.findById(id);
        if (book.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return mapToBookResponseDto(book.get());
    }

    public PageResponse<BookResponseDto> getAllBooks(PageCriteria criteria) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(criteria.getDirection()),
                criteria.getSortBy()
        );

        Pageable pageable = PageRequest.of(
                criteria.getPage(),
                criteria.getCount(),
                sort
        );

        Page<BookEntity> page = bookRepository.findAll(pageable);

        if (page.isEmpty()) {
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }

        List<BookResponseDto> data = page.getContent()
                .stream()
                .map(BookMapper::mapToBookResponseDto)
                .toList();

        return PageResponse.<BookResponseDto>builder()
                .data(data)
                .page(page.getNumber())
                .count(page.getSize())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .build();
    }

    public void deleteBookById(Long id){
        var book = bookRepository.findById(id);
        if (book.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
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

    public List<BookResponseDto> searchBooksByTitle(String title){
        var list = bookRepository.findByTitleContainingIgnoreCase(title);
        if (list.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return list.stream().map(BookMapper::mapToBookResponseDto).toList();
    }

    public List<BookResponseDto> searchBooksByAuthorName(String name){
        var list = bookRepository.findBooksByAuthorName(name);
        if (list.isEmpty()){
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return list.stream().map(BookMapper::mapToBookResponseDto).toList();
    }

    public List<BookResponseDto> searchBooks(String title, String author){
        List<BookEntity> list;

        if (title != null && author != null) {
            list = bookRepository
                    .findByTitleContainingIgnoreCaseAndAuthorFullNameContainingIgnoreCase(title, author);

        } else if (title != null) {
            list = bookRepository.findByTitleContainingIgnoreCase(title);

        } else if (author != null) {
            list = bookRepository.findBooksByAuthorName(author);

        } else {
            list = bookRepository.findAll();
        }

        if (list.isEmpty()) {
            throw new BookNotFoundException(BOOK_NOT_FOUND);
        }
        return list.stream().map(BookMapper::mapToBookResponseDto).toList();
    }

    @Transactional
    public void createBookAndAuthor(CreateBookAndAuthorRequestDto dto){
        var author = mapToAuthor(dto);
        authorRepository.save(author);

        var book = mapToBook(dto, author);
        bookRepository.save(book);
    }
}
