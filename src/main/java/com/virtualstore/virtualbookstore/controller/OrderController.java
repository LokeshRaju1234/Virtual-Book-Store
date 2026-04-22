package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.dto.OrderResponse;
import com.virtualstore.virtualbookstore.model.Order;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.service.OrderService;
import com.virtualstore.virtualbookstore.service.UserPrincipal;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/checkout")
    public ResponseEntity<OrderResponse> checkout(
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        User user = userPrincipal.getUser();
        return ResponseEntity.ok(service.checkOut(user));
    }
}