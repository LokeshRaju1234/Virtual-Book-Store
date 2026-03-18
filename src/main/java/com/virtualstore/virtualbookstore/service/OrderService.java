package com.virtualstore.virtualbookstore.service;

import com.virtualstore.virtualbookstore.model.*;
import com.virtualstore.virtualbookstore.repository.BookRepository;
import com.virtualstore.virtualbookstore.repository.CartRepository;
import com.virtualstore.virtualbookstore.repository.OrderItemRepository;
import com.virtualstore.virtualbookstore.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {
    //why not orderItem repository -->bcz of CascadeType.ALL in Order mapped with orderItems
    //Any changes in Order will be also done in OrderItems by Hibernate

    //When you do:
    //orderRepository.save(order);

    //Hibernate automatically:
    //
    //saves Order
    //saves ALL OrderItems
    //links them
    //OrderItems are lifecycle-dependent on Order, so we persist them using cascade."
    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final BookRepository bookRepository;

    public OrderService(OrderRepository orderRepository,
                        CartRepository cartRepository,
                        BookRepository bookRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.bookRepository = bookRepository;
    }

    public Order checkOut(User user)
    {
        Cart cart = cartRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Cart Not found"));

        if(cart.getItems().isEmpty())
        {
            throw new RuntimeException("Cart is empty");
        }

        List<OrderItem> orderItems = new ArrayList<>();
        double total = 0;

        for(CartItem cartItem : cart.getItems())
        {
            Book book = cartItem.getBook();

            //check stock
            if(book.getStock() < cartItem.getQuantity())
            {
                throw new RuntimeException("not enough stock for " + book.getTitle());
            }

            //deduct stock
            book.setStock(book.getStock() - cartItem.getQuantity());
            bookRepository.save(book);

            //create OrderItem
            //OrderItem represents a snapshot of purchase data, including price and quantity at the time of checkout.
            //Converts cart → order format -->CartItem is temporary after doing checkoput the orderItem must collect the items in Cart
            //OrderItem is permanent,fixed ->CartItem is volatile (temporary) ,can Change
            OrderItem orderItem = OrderItem.builder()
                    .book(book)
                    .quantity(cartItem.getQuantity())
                    .price(book.getPrice())
                    .build();

            orderItems.add(orderItem);
            total += book.getPrice() * cartItem.getQuantity();
        }

        //Create Order
        Order order = Order.builder()
                .user(user)
                .items(orderItems)
                .totalAmount(total)
                .status("PLACED")
                .createAt(LocalDateTime.now())
                .build();

        //Set order reference
        for (OrderItem item : orderItems) {
            item.setOrder(order);
        }

        //Save Order
        Order savedOrder = orderRepository.save(order);

        // Clear Cart
        cart.getItems().clear();
        cartRepository.save(cart);

        return savedOrder;
    }
}
