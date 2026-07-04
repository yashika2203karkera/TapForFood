package com.Tapforfood.controller;

import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.model.Order;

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

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
        double totalAmount = Double.parseDouble(request.getParameter("totalAmount"));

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

        if (orderId != -1) {

            HttpSession session = request.getSession();

            session.setAttribute("orderId", orderId);

            // Estimated delivery after 30 minutes
            LocalTime deliveryTime = LocalTime.now().plusMinutes(30);

            String estimatedTime = deliveryTime.format(
                    DateTimeFormatter.ofPattern("hh:mm a"));

            session.setAttribute("deliveryTime", estimatedTime);

            response.sendRedirect("success.jsp");

        } else {

            response.sendRedirect("checkout.jsp?error=1");

        }
    }
}