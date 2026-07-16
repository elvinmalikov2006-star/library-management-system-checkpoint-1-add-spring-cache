package com.example.mslibrarymanagementsystem.dao.repository;

import com.example.mslibrarymanagementsystem.dao.entity.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {
}
