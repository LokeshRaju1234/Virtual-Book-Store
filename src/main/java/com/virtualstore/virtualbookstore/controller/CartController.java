package com.virtualstore.virtualbookstore.controller;

import com.virtualstore.virtualbookstore.dto.CartResponse;
import com.virtualstore.virtualbookstore.model.Cart;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.repository.CartItemRepo;
import com.virtualstore.virtualbookstore.repository.CartRepository;
import com.virtualstore.virtualbookstore.service.CartService;
import com.virtualstore.virtualbookstore.service.UserPrincipal;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {


    private final CartService service;

    public CartController(CartService service)
    {
        this.service = service;
    }

    @PostMapping("/add")
    public ResponseEntity<CartResponse>addItem(@AuthenticationPrincipal UserPrincipal userPrincipal,
                                               @RequestParam Long bookId,
                                               @RequestParam Integer quantity)
    {
        User user = userPrincipal.getUser();
        Cart cart = service.addItem(user, bookId, quantity);
        return ResponseEntity.ok(service.mapToResponse(cart));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<CartResponse> removeItem(
            @AuthenticationPrincipal UserPrincipal userPrincipal,
            @RequestParam Long bookId) {

        User user = userPrincipal.getUser();
        Cart cart = service.removeItem(user, bookId);

        return ResponseEntity.ok(service.mapToResponse(cart));
    }

    @GetMapping
    public ResponseEntity<CartResponse> viewCart(
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        User user = userPrincipal.getUser();
        Cart cart = service.viewCart(user);

        return ResponseEntity.ok(service.mapToResponse(cart));
    }

    //for clearing entire cart
    @DeleteMapping("/clear")
    public ResponseEntity<CartResponse> clearCart(
            @AuthenticationPrincipal UserPrincipal userPrincipal) {

        User user = userPrincipal.getUser();
        Cart cart = service.clearCart(user);

        return ResponseEntity.ok(service.mapToResponse(cart));
    }

    @PutMapping("/update")
    public ResponseEntity<CartResponse> updateQuantity(@AuthenticationPrincipal UserPrincipal userPrincipal,
                                                       @RequestParam Long bookId,
                                                        @RequestParam Integer quantity)
    {
        User user = userPrincipal.getUser();
        Cart cart = service.updateQuantity(user,bookId,quantity);

        return ResponseEntity.ok(service.mapToResponse(cart));
    }
}
