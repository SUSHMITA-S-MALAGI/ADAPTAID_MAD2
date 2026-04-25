package com.example.adaptaid.utils;

import com.example.adaptaid.models.CartModel;
import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private ArrayList<CartModel> cartItems;

    private CartManager() {
        this.cartItems = new ArrayList<>();
    }

    public static CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public void addToCart(CartModel item) {
        // Check if product already exists in cart
        for (CartModel cartItem : cartItems) {
            if (cartItem.getProductId() == item.getProductId()) {
                // If exists, increase quantity
                cartItem.setQuantity(cartItem.getQuantity() + item.getQuantity());
                return;
            }
        }
        // If not exists, add new item
        cartItems.add(item);
    }

    public void removeFromCart(int productId) {
        for (int i = 0; i < cartItems.size(); i++) {
            if (cartItems.get(i).getProductId() == productId) {
                cartItems.remove(i);
                break;
            }
        }
    }

    public void updateQuantity(int productId, int newQuantity) {
        for (CartModel item : cartItems) {
            if (item.getProductId() == productId) {
                item.setQuantity(newQuantity);
                break;
            }
        }
    }

    public ArrayList<CartModel> getCartItems() {
        return cartItems;
    }

    public void clearCart() {
        cartItems.clear();
    }

    public double getTotalPrice() {
        double total = 0;
        for (CartModel item : cartItems) {
            try {
                double price = Double.parseDouble(item.getPrice().replaceAll("[^\\d.]", ""));
                total += price * item.getQuantity();
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return total;
    }

    public int getTotalItems() {
        int total = 0;
        for (CartModel item : cartItems) {
            total += item.getQuantity();
        }
        return total;
    }
}
