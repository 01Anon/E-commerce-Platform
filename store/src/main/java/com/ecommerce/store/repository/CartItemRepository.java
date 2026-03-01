package com.ecommerce.store.repository;

import com.ecommerce.store.model.CartItem;
import com.ecommerce.store.model.User;
import com.ecommerce.store.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    void deleteByUser(User user);
}
