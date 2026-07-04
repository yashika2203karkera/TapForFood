package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DeleteRestaurantServlet")
public class DeleteRestaurantServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO =
            new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(request.getParameter("id"));

        restaurantDAO.deleteRestaurant(id);

        response.sendRedirect("AdminRestaurantServlet");
    }
}