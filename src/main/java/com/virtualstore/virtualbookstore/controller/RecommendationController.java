package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.service.RecommendationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService service;

    public RecommendationController(RecommendationService service) {
        this.service = service;
    }

    //recommend by category
    @GetMapping("/category")
    public List<Book> bycategory(@RequestParam String category)
    {
        return service.recommendByCategory(category);
    }

    //top rated books
    @GetMapping("/top-rated")
    public List<Book> topBooks()
    {
        return service.topratedBooks();
    }
}
