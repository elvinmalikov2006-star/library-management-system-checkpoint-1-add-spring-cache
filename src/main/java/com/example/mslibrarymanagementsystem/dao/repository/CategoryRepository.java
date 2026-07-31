package com.example.mslibrarymanagementsystem.dao.repository;

import com.example.mslibrarymanagementsystem.dao.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {
}
