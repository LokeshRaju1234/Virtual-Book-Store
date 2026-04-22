package com.virtualstore.virtualbookstore.repository;

import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.model.Order;
import com.virtualstore.virtualbookstore.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
    boolean existsByUserAndItemsBook(User user, Book book);
}
