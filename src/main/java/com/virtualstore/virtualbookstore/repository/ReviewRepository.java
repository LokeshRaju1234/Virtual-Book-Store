package com.virtualstore.virtualbookstore.repository;

import com.virtualstore.virtualbookstore.model.Review;
import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long>
{

    Optional<Review> findByUserAndBook(User user, Book book);

    List<Review> findByBook(Book book);
}