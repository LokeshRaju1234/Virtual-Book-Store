package com.virtualstore.virtualbookstore.repository;

import com.virtualstore.virtualbookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


//hanldes all database operations for book entity
@Repository
public interface BookRepository extends JpaRepository<Book,Long>
{
    List<Book> findByTitleIgnoreCase(String title);
    List<Book> findByCategoryIgnoreCase(String category);

    List<Book> findTop5ByCategoryOrderByAverageRating(String category);
    List<Book> findTop5ByOrderByAverageRatingDesc();
}
