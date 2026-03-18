package com.virtualstore.virtualbookstore.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "order_items")
public class OrderItem
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "order_id")//order_id will references primary key of Order
    @JsonBackReference
    private Order order;//many items belong to one order

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;//many items from different customers belongs to one book

   private Integer quantity;
   private Double price;

}
