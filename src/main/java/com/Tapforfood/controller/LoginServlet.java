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
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        User user = userDAO.loginUser(email, password);

        if (user != null) {

            HttpSession session = request.getSession();

            session.setAttribute("loggedInUser", user);
            session.setAttribute("username", user.getFullName());

            if ("ADMIN".equalsIgnoreCase(user.getRole())) {

                response.sendRedirect("AdminDashboardServlet");

            } else {

                response.sendRedirect("RestaurantServlet");

            }

        } else {

            response.sendRedirect("login.jsp?error=1");

        }
    }
}