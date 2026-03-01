package com.ecommerce.store.repository;

import com.ecommerce.store.model.Order;
import com.ecommerce.store.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserOrderByCreatedAtDesc(User user);
    Optional<Order> findByStripeSessionId(String sessionId);
}

