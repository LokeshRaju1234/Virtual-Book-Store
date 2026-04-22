package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.service.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService service;

    public BookController(BookService service)
    {

        this.service = service;//injecting Bookservice to manage oper
    }

    //add a book
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book)
    {
        return ResponseEntity.ok(service.addBook(book));
    }

    //Get All books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks()
    {
        return ResponseEntity.ok(service.getAllBooks());
    }

    //get book by it's ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id)
    {
        return ResponseEntity.ok(service.getBookByID(id));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,@RequestBody Book book)
        {
            return ResponseEntity.ok(service.updateExistingBook(id,book));
        }


        @PreAuthorize("hasRole('ADMIN')")
        @DeleteMapping("/{id}")
        public ResponseEntity<String>  deleteBookById(@PathVariable Long id)
        {
            service.deleteBook(id);
            return ResponseEntity.ok("Book deleted successfully");
        }

        @GetMapping("/search")
        public ResponseEntity<List<Book>> searchBooks(@RequestParam String title)
        {
            return ResponseEntity.ok(service.searchByTitle(title));
        }

    @GetMapping("/category")
    public ResponseEntity<List<Book>> filterBooks(@RequestParam String category)
    {
        return ResponseEntity.ok(service.searchByCategory(category));
    }


    //for scalable data retrieval we use pagination it already supports sorting sort by price ac or desc
    @GetMapping("/page")
    public ResponseEntity<Page<Book>> getBooksWithPagination(Pageable pageable)
    {
        return ResponseEntity.ok(service.getBooksWithPagination(pageable));//Spring automatically handles page parameters.
    }
}
