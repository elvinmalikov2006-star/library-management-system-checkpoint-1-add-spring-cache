package com.example.mslibrarymanagementsystem.dao.repository;

import com.example.mslibrarymanagementsystem.dao.entity.BookEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<BookEntity, Long> {

    List<BookEntity> findByTitleContainingIgnoreCase(String title);

    @Query("select b from BookEntity b where lower(b.author.fullName) like lower(concat('%', :name, '%') ) ")
    List<BookEntity> findBooksByAuthorName(@Param("name") String name);

    List<BookEntity> findByTitleContainingIgnoreCaseAndAuthorFullNameContainingIgnoreCase(
            String title, String author);

    @EntityGraph(attributePaths = "author")
    Page<BookEntity> findAll(Pageable pageable);
}
