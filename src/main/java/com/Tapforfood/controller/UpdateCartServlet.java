package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.CartDAO;
import com.Tapforfood.daoimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO = new CartDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));
        int userId = Integer.parseInt(request.getParameter("userId"));

        boolean status = cartDAO.updateQuantity(cartItemId, quantity);

        if (status) {
            response.sendRedirect("CartServlet?userId=" + userId);
        } else {
            response.sendRedirect("cart.jsp?error=1");
        }
    }
}