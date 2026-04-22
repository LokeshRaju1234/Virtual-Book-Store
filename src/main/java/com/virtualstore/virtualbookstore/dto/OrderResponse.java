package com.virtualstore.virtualbookstore.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class OrderResponse
{
    private Long orderId;
    private String status;
    private double totalMoney;
    private List<OrderItemResponse> items; //to save the order item
}
