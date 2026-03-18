package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.exception.BookNotFoundException;
import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.repository.BookRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService
{
    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;//injecting repository via constructoe
    }

    //creating book
    public Book addBook(Book book)
    {
        return repository.save(book);
    }

    //retrieving book
    public List<Book> getAllBooks()
    {

        return repository.findAll();
    }

    //read by ID
    public Book getBookByID(Long id)
    {
        return repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    //updating existing book
    public Book updateExistingBook(Long id,Book updatedBook)
    {
        Book existing = getBookByID(id);//getting the existing book
        existing.setTitle(updatedBook.getTitle());//updating book with new details
        existing.setAuthor(updatedBook.getAuthor());
        existing.setDescription(updatedBook.getDescription());
        existing.setCategory(updatedBook.getCategory());
        existing.setPrice(updatedBook.getPrice());
        existing.setStock(updatedBook.getStock());
        existing.setIsbn(updatedBook.getIsbn());

        return repository.save(existing);
    }

    //deleting the book
    public void deleteBook(Long id)
    {
        repository.deleteById(id);
    }

    //search by title
    public List<Book> searchByTitle(String title)
    {
        return repository.findByTitleIgnoreCase(title);
    }

    //search by category
    public List<Book> searchByCategory(String category)
    {
        return repository.findByCategoryIgnoreCase(category);
    }


    //adding pagination to the application so it will not retrieve all books
    public Page<Book> getBooksWithPagination(Pageable pageable)
    {
        return repository.findAll(pageable);
    }
}
