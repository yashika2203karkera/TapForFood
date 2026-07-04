package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.Cart;
import com.Tapforfood.model.CartItem;

public interface CartDAO {

    boolean addToCart(int userId, int menuItemId, int quantity);

    List<CartItem> getCartItems(int userId);

    boolean updateQuantity(int cartItemId, int quantity);

    boolean removeItem(int cartItemId);

    double getCartTotal(int userId);

    boolean clearCart(int userId);
}