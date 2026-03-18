package com.virtualstore.virtualbookstore.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartItemResponse {

    private Long bookId;
    private String title;
    private Double price;
    private Integer quantity;
}