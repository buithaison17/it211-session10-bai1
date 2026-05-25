package com.example.bai1.service;

import com.example.bai1.model.entity.CartItem;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CartItemService {
    private List<CartItem> cartItems;

    public CartItemService() {
        this.cartItems = new ArrayList<>();
    }

    public CartItem createCartItem(CartItem cartItem) {
        cartItems.add(cartItem);
        return cartItem;
    }

    public List<CartItem> getCartItemByUserId(String userId) {
        return cartItems.stream()
                .filter(cartItem -> cartItem.getUserId().equals(userId))
                .toList();
    }
}
