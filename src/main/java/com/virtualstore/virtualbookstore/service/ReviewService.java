package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.model.Review;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.repository.BookRepository;
import com.virtualstore.virtualbookstore.repository.OrderRepository;
import com.virtualstore.virtualbookstore.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService
{

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final OrderRepository orderRepository;

    public ReviewService(ReviewRepository reviewRepository, BookRepository bookRepository, OrderRepository orderRepository)
    {
        this.reviewRepository = reviewRepository;
        this.bookRepository = bookRepository;
        this.orderRepository = orderRepository;
    }

    public Review add(User user, Long bookId, int rating,String comment)
    {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        //check if user purchased the book
        boolean ispurchased = orderRepository.existsByUserAndItemsBook(user,book);

        if(!ispurchased)
        {
            throw new RuntimeException("You must purchase the book before review");
        }

        //check existing review
        Review review = reviewRepository.findByUserAndBook(user,book)
                .orElse(new Review());//create a new review

        review.setUser(user);
        review.setBook(book);
        review.setComment(comment);
        review.setRating(rating);
        review.setCreatedAt(LocalDateTime.now());

        Review saved = reviewRepository.save(review);
        updateAverageRating(book);
        return saved;
    }

    private void updateAverageRating(Book book)
    {
        List<Review> reviews = reviewRepository.findByBook(book);
        double avg = reviews.stream()
                .mapToInt(Review::getRating)
                .average()
                .orElse(0);

        book.setAverageRating(avg);
        bookRepository.save(book);
    }
}
