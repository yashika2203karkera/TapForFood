package com.Tapforfood.controller;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import java.util.List;

import com.Tapforfood.dao.CartDAO;
import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.dao.OrderItemDAO;

import com.Tapforfood.daoimpl.CartDAOImpl;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.daoimpl.OrderItemDAOImpl;

import com.Tapforfood.model.CartItem;
import com.Tapforfood.model.Order;
import com.Tapforfood.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO = new OrderDAOImpl();
    private CartDAO cartDAO = new CartDAOImpl();
    private OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        double totalAmount = cartDAO.getCartTotal(userId);

        String deliveryAddress = request.getParameter("deliveryAddress");
        String paymentMethod = request.getParameter("paymentMethod");

        Order order = new Order();

        order.setUserId(userId);
        order.setRestaurantId(restaurantId);
        order.setTotalAmount(totalAmount);
        order.setDeliveryAddress(deliveryAddress);
        order.setPaymentMethod(paymentMethod);
        order.setPaymentStatus("Pending");
        order.setOrderStatus("Placed");

        // Save order and get generated Order ID
        int orderId = orderDAO.placeOrder(order);
        System.out.println("Generated Order ID = " + orderId);
        if (orderId != -1) {
        	
        	System.out.println("Entered if(orderId != -1)");

        	List<CartItem> cartItems = cartDAO.getCartItems(userId);

        	System.out.println("Cart Size = " + cartItems.size());

        	for (CartItem cartItem : cartItems) {

        	    System.out.println("---------------------");
        	    System.out.println("Menu ID : " + cartItem.getItemId());
        	    System.out.println("Quantity : " + cartItem.getQuantity());
        	    System.out.println("Price : " + cartItem.getPrice());

        	    OrderItem orderItem = new OrderItem();

        	    orderItem.setOrderId(orderId);
        	    orderItem.setMenuItemId(cartItem.getItemId());
        	    orderItem.setQuantity(cartItem.getQuantity());
        	    orderItem.setPriceAtPurchase(cartItem.getPrice());

        	    boolean inserted = orderItemDAO.addOrderItem(orderItem);

        	    System.out.println("Inserted = " + inserted);
        	}

            // Clear cart after successful order
        	boolean cleared = cartDAO.clearCart(userId);
        	System.out.println("Cart Cleared = " + cleared);

            HttpSession session = request.getSession();

            session.setAttribute("orderId", orderId);

            LocalTime deliveryTime = LocalTime.now().plusMinutes(30);

            String estimatedTime =
                    deliveryTime.format(DateTimeFormatter.ofPattern("hh:mm a"));

            session.setAttribute("deliveryTime", estimatedTime);

            response.sendRedirect("success.jsp");

        } else {

        	response.sendRedirect("CheckoutServlet?userId=" + userId + "&error=1");

        }
    }
}