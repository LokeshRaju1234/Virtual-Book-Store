package com.virtualstore.virtualbookstore.model;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne//many items belong to one user only
    @JoinColumn(name = "user_id")//creates column user_id which references primary key in User Table
    public User user; //

    private Double totalAmount;

    private String status;

    private LocalDateTime createAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)//for svae/add or delete operations we use CascadeType.ALL
    @JsonManagedReference
    private List<OrderItem> items = new ArrayList<>();//one order can have multiple items
}

