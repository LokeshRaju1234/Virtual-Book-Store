package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.model.Review;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.service.ReviewService;
import com.virtualstore.virtualbookstore.service.UserPrincipal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviews")
public class ReviewController
{
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService)
    {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<Review> addReview( @AuthenticationPrincipal UserPrincipal userPrincipal,
                                             @RequestParam Long bookId,
                                             @RequestParam int rating,
                                             @RequestParam String comment)
    {
        User user = userPrincipal.getUser();
        return ResponseEntity.ok(reviewService.add(user,bookId,rating,comment));
    }
}
