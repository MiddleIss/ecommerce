package com.demo.ecommerce.repository;


import com.demo.ecommerce.model.Order;
import com.demo.ecommerce.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserAndStatus(User user, String status);
    List<Order> findByUserOrderByCreatedAtDesc(User user);

    @Query("SELECT o FROM Order o WHERE o.user = :user AND o.product.id = :productId AND o.status = 'CART'")
    Optional<Order> findCartItem(@Param("user") User user, @Param("productId") Long productId);

    @Modifying
    @Query("DELETE FROM Order o WHERE o.user = :user AND o.status = 'CART'")
    void clearCart(@Param("user") User user);
}
