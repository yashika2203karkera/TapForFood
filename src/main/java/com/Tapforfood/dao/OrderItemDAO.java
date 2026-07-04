package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.OrderItem;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem orderItem);

    List<OrderItem> getOrderItemsByOrderId(int orderId);



}