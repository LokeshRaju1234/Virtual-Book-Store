package com.virtualstore.virtualbookstore.repository;

import com.virtualstore.virtualbookstore.model.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long>
{

}
