package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity;
import com.example.mslibrarymanagementsystem.dao.repository.AuthorRepository;
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto;
import com.example.mslibrarymanagementsystem.dto.AuthorResponseDto;
import com.example.mslibrarymanagementsystem.exception.AuthorNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.AuthorMapper;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.mslibrarymanagementsystem.mapper.AuthorMapper.mapToAuthorEntity;
import static com.example.mslibrarymanagementsystem.mapper.AuthorMapper.mapToAuthorResponseDto;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private static final String AUTHOR_NOT_FOUND = "Author not found";

    public void createNewAuthor(AuthorRequestDto dto){
        authorRepository.save(mapToAuthorEntity(dto));
    }

    public AuthorResponseDto getAuthorById(Long id){
        var author = authorRepository.findById(id);
        if (author.isEmpty()){
            throw new AuthorNotFoundException(AUTHOR_NOT_FOUND);
        }
        return mapToAuthorResponseDto(author.get());
    }

    public PageResponse<AuthorResponseDto> getAllAuthors(PageCriteria criteria) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(criteria.getDirection()),
                criteria.getSortBy()
        );

        Pageable pageable = PageRequest.of(
                criteria.getPage(),
                criteria.getCount(),
                sort
        );

        Page<AuthorEntity> page = authorRepository.findAll(pageable);

        if (page.isEmpty()) {
            throw new AuthorNotFoundException(AUTHOR_NOT_FOUND);
        }

        List<AuthorResponseDto> data = page.getContent()
                .stream()
                .map(AuthorMapper::mapToAuthorResponseDto)
                .toList();

        return PageResponse.<AuthorResponseDto>builder()
                .data(data)
                .page(page.getNumber())
                .count(page.getSize())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .build();
    }

    public void deleteAuthorById(Long id){
        authorRepository.deleteById(id);
    }

    public void updateAuthorById(Long id, AuthorRequestDto dto){
        var author = authorRepository.findById(id);
        if (author.isEmpty()){
            throw new AuthorNotFoundException(AUTHOR_NOT_FOUND);
        }
        var newAuthor = author.get();
        newAuthor.setFullName(dto.getFullName());
        authorRepository.save(newAuthor);
    }
}
