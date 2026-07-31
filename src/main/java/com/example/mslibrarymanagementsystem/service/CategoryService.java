package com.example.mslibrarymanagementsystem.service;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dao.entity.CategoryEntity;
import com.example.mslibrarymanagementsystem.dao.repository.CategoryRepository;
import com.example.mslibrarymanagementsystem.dto.CategoryRequestDto;
import com.example.mslibrarymanagementsystem.dto.CategoryResponseDto;
import com.example.mslibrarymanagementsystem.exception.CategoryNotFoundException;
import com.example.mslibrarymanagementsystem.mapper.CategoryMapper;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.example.mslibrarymanagementsystem.mapper.CategoryMapper.mapToCategoryEntity;
import static com.example.mslibrarymanagementsystem.mapper.CategoryMapper.mapToCategoryResponseDto;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final String CATEGORY_NOT_FOUND = "Category not found";

    public void createNewCategory(CategoryRequestDto dto){
        categoryRepository.save(mapToCategoryEntity(dto));
    }

    public CategoryResponseDto getCategoryById(Long id){
        var category = categoryRepository.findById(id);
        if (category.isEmpty()){
            throw new CategoryNotFoundException(CATEGORY_NOT_FOUND);
        }
        return mapToCategoryResponseDto(category.get());
    }

    public void deleteCategoryById(Long id){
        var category = categoryRepository.findById(id);
        if (category.isEmpty()){
            throw new CategoryNotFoundException(CATEGORY_NOT_FOUND);
        }
        categoryRepository.deleteById(id);
    }

    public void updateCategoryById(CategoryRequestDto dto, Long id){
        var category = categoryRepository.findById(id);
        if (category.isEmpty()){
            throw new CategoryNotFoundException(CATEGORY_NOT_FOUND);
        }
        var newCategory = category.get();
        newCategory.setName(dto.getName());
        categoryRepository.save(newCategory);
    }

    public PageResponse<CategoryResponseDto> getAllCategories(PageCriteria criteria) {
        Sort sort = Sort.by(
                Sort.Direction.fromString(criteria.getDirection()),
                criteria.getSortBy()
        );

        Pageable pageable = PageRequest.of(
                criteria.getPage(),
                criteria.getCount(),
                sort
        );

        Page<CategoryEntity> page = categoryRepository.findAll(pageable);

        if (page.isEmpty()) {
            throw new CategoryNotFoundException(CATEGORY_NOT_FOUND);
        }

        List<CategoryResponseDto> data = page.getContent()
                .stream()
                .map(CategoryMapper::mapToCategoryResponseDto)
                .toList();

        return PageResponse.<CategoryResponseDto>builder()
                .data(data)
                .page(page.getNumber())
                .count(page.getSize())
                .totalPages(page.getTotalPages())
                .totalElements(page.getTotalElements())
                .build();
    }
}
