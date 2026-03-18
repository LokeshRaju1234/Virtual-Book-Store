package com.virtualstore.virtualbookstore.dto;

import lombok.*;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CartResponse {

    private List<CartItemResponse> items;
    private Double totalAmount;
}