package com.Tapforfood.controller;
import com.Tapforfood.dao.CartDAO;
import com.Tapforfood.daoimpl.CartDAOImpl;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    	int userId = Integer.parseInt(request.getParameter("userId"));

    	CartDAO cartDAO = new CartDAOImpl();

    	double total = cartDAO.getCartTotal(userId);

    	request.setAttribute("userId", userId);
    	request.setAttribute("total", total);

    	request.getRequestDispatcher("checkout.jsp").forward(request, response);
    }
}