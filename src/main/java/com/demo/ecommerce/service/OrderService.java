package com.demo.ecommerce.service;


import com.demo.ecommerce.model.*;
import com.demo.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private ProductService productService;

    public List<Order> getCart(User user) {
        return orderRepository.findByUserAndStatus(user, "CART");
    }

    public List<Order> getUserOrders(User user) {
        return orderRepository.findByUserOrderByCreatedAtDesc(user);
    }

    @Transactional
    public Order addToCart(User user, Long productId, Integer quantity) {
        Product product = productService.getProductById(productId);

        if (product.getStock() < quantity) {
            throw new RuntimeException("Недостаточно товара на складе");
        }

        // Check if already in cart
        Order existingItem = orderRepository.findCartItem(user, productId).orElse(null);

        if (existingItem != null) {
            existingItem.setQuantity(existingItem.getQuantity() + quantity);
            return orderRepository.save(existingItem);
        } else {
            Order order = new Order();
            order.setUser(user);
            order.setProduct(product);
            order.setQuantity(quantity);
            order.setStatus("CART");
            return orderRepository.save(order);
        }
    }

    @Transactional
    public void checkout(User user) {
        List<Order> cartItems = getCart(user);

        for (Order item : cartItems) {
            Product product = item.getProduct();
            if (product.getStock() < item.getQuantity()) {
                throw new RuntimeException("Недостаточно товара на складе: " + product.getName());
            }

            product.setStock(product.getStock() - item.getQuantity());
            item.setStatus("ORDERED");
            orderRepository.save(item);
        }
    }

    @Transactional
    public void clearCart(User user) {
        orderRepository.clearCart(user);
    }

    public void updateOrderStatus(Long orderId, String status) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Товар не найден"));
        order.setStatus(status);
        orderRepository.save(order);
    }
}
