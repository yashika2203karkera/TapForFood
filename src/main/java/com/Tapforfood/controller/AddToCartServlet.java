package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.CartDAO;
import com.Tapforfood.daoimpl.CartDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CartDAO cartDAO = new CartDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = Integer.parseInt(request.getParameter("userId"));
        int menuItemId = Integer.parseInt(request.getParameter("menuItemId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        boolean status = cartDAO.addToCart(userId, menuItemId, quantity);

        if (status) {
            response.sendRedirect("CartServlet?userId=" + userId);
        } else {
            response.sendRedirect("menu.jsp?error=1");
        }
    }
}