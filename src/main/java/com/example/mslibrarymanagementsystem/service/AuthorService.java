package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.dao.entity.AuthorEntity;
import com.example.mslibrarymanagementsystem.dao.repository.AuthorRepository;
import com.example.mslibrarymanagementsystem.dto.AuthorRequestDto;
import com.example.mslibrarymanagementsystem.dto.AuthorResponseDto;
import com.example.mslibrarymanagementsystem.exception.AuthorNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.AuthorMapper;
import lombok.RequiredArgsConstructor;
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

    public List<AuthorResponseDto> getAllAuthors(){
        List<AuthorEntity> list = authorRepository.findAll();
        if (list.isEmpty()){
            throw new AuthorNotFoundException(AUTHOR_NOT_FOUND);
        }
        return list.stream().map(AuthorMapper::mapToAuthorResponseDto)
                .toList();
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
