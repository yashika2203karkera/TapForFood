package com.Tapforfood.dao;

import java.util.List;

import com.Tapforfood.model.Order;

public interface OrderDAO {

    int placeOrder(Order order);

    List<Order> getOrdersByUser(int userId);


    
    public int getOrderCount();
    
    List<Order> getRecentOrders();
    
    List<Order> getAllOrders();

    Order getOrderById(int orderId);
    
    boolean updateOrderStatus(int orderId, String status);
}