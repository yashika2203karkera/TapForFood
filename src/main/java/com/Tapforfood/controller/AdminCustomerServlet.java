package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.UserDAO;
import com.Tapforfood.daoimpl.UserDAOImpl;
import com.Tapforfood.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AdminCustomerServlet")
public class AdminCustomerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    	String keyword = request.getParameter("keyword");

    	List<User> users;

    	if (keyword != null && !keyword.trim().isEmpty()) {
    	    users = userDAO.searchUsers(keyword);
    	} else {
    	    users = userDAO.getAllUsers();
    	}

        request.setAttribute("users", users);

        request.getRequestDispatcher("adminCustomers.jsp")
               .forward(request, response);
    }
}