package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;
import com.Tapforfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AddRestaurantServlet")
public class AddRestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        Restaurant restaurant = new Restaurant();

        restaurant.setName(request.getParameter("name"));
        restaurant.setCuisineType(request.getParameter("cuisineType"));
        restaurant.setAddress(request.getParameter("address"));
        restaurant.setPhoneNumber(request.getParameter("phoneNumber"));
        restaurant.setRating(
                Double.parseDouble(request.getParameter("rating")));
        restaurant.setImageUrl(request.getParameter("imageUrl"));

        boolean added = restaurantDAO.addRestaurant(restaurant);

        if (added) {
            response.sendRedirect("AdminRestaurantServlet");
        } else {
            response.getWriter().println("Failed to add restaurant.");
        }
    }
}