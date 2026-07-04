package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.MenuDAO;
import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.dao.ReviewDAO;
import com.Tapforfood.dao.UserDAO;

import com.Tapforfood.daoimpl.MenuDAOImpl;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;
import com.Tapforfood.daoimpl.ReviewDAOImpl;
import com.Tapforfood.daoimpl.UserDAOImpl;

import com.Tapforfood.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();
    private MenuDAO menuDAO = new MenuDAOImpl();
    private OrderDAO orderDAO = new OrderDAOImpl();
    private UserDAO userDAO = new UserDAOImpl();
    private ReviewDAO reviewDAO = new ReviewDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int restaurantCount = restaurantDAO.getRestaurantCount();

        int menuCount = menuDAO.getMenuCount();

        int orderCount = orderDAO.getOrderCount();

        int customerCount = userDAO.getUserCount();

        int reviewCount = reviewDAO.getReviewCount();

        List<Order> recentOrders = orderDAO.getRecentOrders();

        request.setAttribute("restaurantCount", restaurantCount);
        request.setAttribute("menuCount", menuCount);
        request.setAttribute("orderCount", orderCount);
        request.setAttribute("customerCount", customerCount);
        request.setAttribute("reviewCount", reviewCount);
        request.setAttribute("recentOrders", recentOrders);

        request.getRequestDispatcher("adminDashboard.jsp")
               .forward(request, response);
    }
}