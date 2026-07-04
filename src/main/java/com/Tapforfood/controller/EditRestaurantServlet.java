package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;
import com.Tapforfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditRestaurantServlet")
public class EditRestaurantServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Restaurant restaurant =
                restaurantDAO.getRestaurantById(id);

        request.setAttribute("restaurant", restaurant);

        request.getRequestDispatcher("editRestaurant.jsp")
               .forward(request, response);
    }
}