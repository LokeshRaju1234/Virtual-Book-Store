package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.dto.CartItemResponse;
import com.virtualstore.virtualbookstore.dto.CartResponse;
import com.virtualstore.virtualbookstore.model.Book;
import com.virtualstore.virtualbookstore.model.Cart;
import com.virtualstore.virtualbookstore.model.CartItem;
import com.virtualstore.virtualbookstore.model.User;
import com.virtualstore.virtualbookstore.repository.BookRepository;
import com.virtualstore.virtualbookstore.repository.CartItemRepo;
import com.virtualstore.virtualbookstore.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService
{
    private BookRepository bookRepository;
    private CartRepository cartRepository;
    private CartItemRepo cartItemRepo;

    //injecting all repositories
    public CartService(BookRepository bookRepository,
                       CartRepository cartRepository,
                       CartItemRepo cartItemRepo)
    {
        this.bookRepository = bookRepository;
        this.cartRepository = cartRepository;
        this.cartItemRepo = cartItemRepo;
    }

    //get or create Cart
    public Cart getOrCreateCart(User user)
    {
        return cartRepository.findByUser(user) //return cart for the existing user if he is created
                .orElseGet(() -> { //else create a cart and save the cart for user
                    Cart cart = Cart.builder()
                            .user(user)
                            .build();
                    return cartRepository.save(cart);
                });
    }

    public Cart addItem(User user,Long bookId,Integer quantity)
    {
        Cart cart = getOrCreateCart(user);//if existing user get his cart
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Optional<CartItem> existingItem = cart.getItems()
                .stream()
                .filter(item -> item.getBook().getId().equals(bookId))
                .findFirst();

        //if the item is already exists in the cart
        if(existingItem.isPresent())
        {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepo.save(item);
        }
        else {
            //create new cart
            CartItem item = CartItem.builder()
                    .cart(cart)
                    .book(book)
                    .quantity(quantity)
                    .build();
            cartItemRepo.save(item);
            cart.getItems().add(item);
        }

        return cartRepository.save(cart);
    }

    //remove Item
    public Cart removeItem(User user,Long bookId)
    {
        Cart cart = getOrCreateCart(user);
        //get all existing items and check the item to remove
        //iterate over every item and delete the item when it will equals
        cart.getItems()
                .removeIf(item -> item.getBook().getId().equals(bookId));

        return cartRepository.save(cart);
    }

    //view cart
    public Cart viewCart(User user)
    {
        return getOrCreateCart(user);
    }

    public CartResponse mapToResponse(Cart cart) {

        List<CartItemResponse> items = cart.getItems().stream()
                .map(item -> CartItemResponse.builder()
                        .bookId(item.getBook().getId())
                        .title(item.getBook().getTitle())
                        .price(item.getBook().getPrice())
                        .quantity(item.getQuantity())
                        .build())
                .toList();

        double total = items.stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        return CartResponse.builder()
                .items(items)
                .totalAmount(total)
                .build();
    }

    // 🔹 CLEAR CART
    public Cart clearCart(User user) {

        Cart cart = getOrCreateCart(user);

        cart.getItems().clear();   // remove all items

        return cartRepository.save(cart);
    }

    public Cart updateQuantity(User user, Long bookId, int quantity)
    {
        Cart cart = getOrCreateCart(user);//create or get user cart if alredy exists

        for(CartItem item : cart.getItems())
        {
            //checking the item that exists in the cart to update quantity
            if(item.getBook().getId().equals(bookId))
            {
                //if quantity becomes = 0 ->remove item
                if(quantity <= 0)
                {
                    cart.getItems().remove(item);
                }
                else {
                    //updating the item with new quantity
                    item.setQuantity(quantity);
                }
                //no need to check for further after finding an item
                break;
            }
        }

        return cartRepository.save(cart);
    }
}


