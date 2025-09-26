package com.demo.ecommerce.controller;


import com.demo.ecommerce.dto.OrderRequest;
import com.demo.ecommerce.dto.OrderResponse;
import com.demo.ecommerce.model.Order;
import com.demo.ecommerce.model.User;
import com.demo.ecommerce.service.OrderService;
import com.demo.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private UserService userService;

    private User getCurrentUser(UserDetails userDetails) {
        return userService.findByEmail(userDetails.getUsername());
    }

    @GetMapping("/cart")
    public List<OrderResponse> getCart(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        return convertToResponse(orderService.getCart(user));
    }

    @GetMapping("/my-orders")
    public List<OrderResponse> getMyOrders(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        return convertToResponse(orderService.getUserOrders(user));
    }

    @PostMapping("/add-to-cart")
    public ResponseEntity<String> addToCart(@AuthenticationPrincipal UserDetails userDetails,
                                            @RequestBody OrderRequest request) {
        User user = getCurrentUser(userDetails);
        orderService.addToCart(user, request.getProductId(), request.getQuantity());
        return ResponseEntity.ok("добавлено в корзину");
    }

    @PostMapping("/checkout")
    public ResponseEntity<String> checkout(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        orderService.checkout(user);
        return ResponseEntity.ok("заказ успешно создан");
    }

    @DeleteMapping("/clear-cart")
    public ResponseEntity<String> clearCart(@AuthenticationPrincipal UserDetails userDetails) {
        User user = getCurrentUser(userDetails);
        orderService.clearCart(user);
        return ResponseEntity.ok("корзина пуста");
    }

    private List<OrderResponse> convertToResponse(List<Order> orders) {
        return orders.stream().map(order -> {
            OrderResponse response = new OrderResponse();
            response.setId(order.getId());
            response.setProductName(order.getProduct().getName());
            response.setProductPrice(order.getProduct().getPrice());
            response.setQuantity(order.getQuantity());
            response.setTotalPrice(order.getProduct().getPrice().multiply(
                    java.math.BigDecimal.valueOf(order.getQuantity())));
            response.setStatus(order.getStatus());
            response.setCreatedAt(order.getCreatedAt());
            return response;
        }).collect(Collectors.toList());
    }
}
