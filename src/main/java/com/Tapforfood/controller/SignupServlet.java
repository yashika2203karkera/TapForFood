package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.UserDAO;
import com.Tapforfood.daoimpl.UserDAOImpl;
import com.Tapforfood.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String password = request.getParameter("password");
        String address = request.getParameter("address");

        User user = new User();

        user.setFullName(fullName);
        user.setEmail(email);
        user.setPhoneNumber(phoneNumber);
        user.setPassword(password);
        user.setDefaultDeliveryAddress(address);

        boolean status = userDAO.registerUser(user);

        if (status) {
            response.sendRedirect("login.jsp");
        } else {
            response.sendRedirect("signup.jsp");
        }
    }
}