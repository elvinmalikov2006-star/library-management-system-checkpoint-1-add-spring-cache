package com.example.mslibrarymanagementsystem.controller;

import com.example.mslibrarymanagementsystem.criteria.PageCriteria;
import com.example.mslibrarymanagementsystem.dto.CategoryRequestDto;
import com.example.mslibrarymanagementsystem.dto.CategoryResponseDto;
import com.example.mslibrarymanagementsystem.response.PageResponse;
import com.example.mslibrarymanagementsystem.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import static org.springframework.http.HttpStatus.CREATED;
import static org.springframework.http.HttpStatus.NO_CONTENT;

@SecurityRequirement(name = "Bearer Authentication")
@Tag(name = "Category Controller", description = "Category Management APIs")
@RestController
@RequiredArgsConstructor
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    @Operation(summary = "create category")
    @PostMapping
    @ResponseStatus(CREATED)
    public void createNewCategory(@Valid @RequestBody CategoryRequestDto dto){
        categoryService.createNewCategory(dto);
    }

    @Operation(summary = "get category by id")
    @GetMapping("/{id}")
    public CategoryResponseDto getCategoryById(@PathVariable Long id){
        return categoryService.getCategoryById(id);
    }

    @Operation(summary = "delete category")
    @DeleteMapping("/{id}")
    @ResponseStatus(NO_CONTENT)
    public void deleteCategoryById(@PathVariable Long id){
        categoryService.deleteCategoryById(id);
    }

    @Operation(summary = "update category")
    @PutMapping("/{id}")
    public void updateCategoryById(@Valid @RequestBody CategoryRequestDto dto, @PathVariable Long id){
        categoryService.updateCategoryById(dto, id);
    }

    @Operation(summary = "get all categories")
    @GetMapping
    public PageResponse<CategoryResponseDto> getAllCategories(PageCriteria criteria){
        return categoryService.getAllCategories(criteria);
    }
}
