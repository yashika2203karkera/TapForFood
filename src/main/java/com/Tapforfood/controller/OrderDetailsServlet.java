package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.dao.OrderItemDAO;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.daoimpl.OrderItemDAOImpl;
import com.Tapforfood.model.Order;
import com.Tapforfood.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/OrderDetailsServlet")
public class OrderDetailsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO = new OrderDAOImpl();

    private OrderItemDAO orderItemDAO =
            new OrderItemDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int orderId =
                Integer.parseInt(request.getParameter("orderId"));

        Order order =
                orderDAO.getOrderById(orderId);

        List<OrderItem> items =
                orderItemDAO.getOrderItemsByOrderId(orderId);

        request.setAttribute("order", order);

        request.setAttribute("items", items);

        request.getRequestDispatcher("orderDetails.jsp")
               .forward(request, response);

    }

}