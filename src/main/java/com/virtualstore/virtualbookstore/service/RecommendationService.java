package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService
{
    private final BookRepository bookRepository;

    public RecommendationService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    //recommendation by category
    public List<Book> recommendByCategory(String category)
    {
        return bookRepository.findTop5ByCategoryOrderByAverageRating(category);
    }

    //top books
    public List<Book> topratedBooks()
    {
        return bookRepository.findTop5ByOrderByAverageRatingDesc();
    }
}
