package com.Tapforfood.dao;

import java.util.List;

import com.Tapforfood.model.Order;

public interface OrderDAO {

    int placeOrder(Order order);

    List<Order> getOrdersByUser(int userId);

    Order getOrderById(int orderId);
}