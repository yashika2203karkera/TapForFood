package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminOrderServlet")
public class AdminOrderServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    	List<Order> orders = orderDAO.getAllOrders();

    	request.setAttribute("orders", orders);

    	request.getRequestDispatcher("adminOrders.jsp")
    	       .forward(request, response);
    }
}