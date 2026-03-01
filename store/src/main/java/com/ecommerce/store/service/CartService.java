package com.ecommerce.store.service;

import com.ecommerce.store.model.*;
import com.ecommerce.store.repository.CartItemRepository;
import com.ecommerce.store.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CartService {
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    public CartService(CartItemRepository cartItemRepository, ProductRepository productRepository) {
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
    }

    public List<CartItem> getCartItems(User user) { return cartItemRepository.findByUser(user); }

    public void addToCart(User user, Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));
        var existing = cartItemRepository.findByUserAndProduct(user, product);
        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + 1);
            cartItemRepository.save(item);
        } else {
            CartItem item = new CartItem();
            item.setUser(user);
            item.setProduct(product);
            item.setQuantity(1);
            cartItemRepository.save(item);
        }
    }

    public void updateQuantity(Long cartItemId, int quantity) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new RuntimeException("Cart item not found"));
        if (quantity <= 0) { cartItemRepository.delete(item); }
        else { item.setQuantity(quantity); cartItemRepository.save(item); }
    }

    public void removeFromCart(Long cartItemId) { cartItemRepository.deleteById(cartItemId); }

    @Transactional
    public void clearCart(User user) { cartItemRepository.deleteByUser(user); }

    public double getTotal(User user) {
        return getCartItems(user).stream()
                .mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity()).sum();
    }
}
