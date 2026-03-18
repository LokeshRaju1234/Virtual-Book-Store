package com.virtualstore.virtualbookstore.repository;

import com.virtualstore.virtualbookstore.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
