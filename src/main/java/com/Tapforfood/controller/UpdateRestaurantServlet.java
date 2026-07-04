package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;
import com.Tapforfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/UpdateRestaurantServlet")
public class UpdateRestaurantServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Restaurant restaurant = new Restaurant();

        restaurant.setRestaurantId(
                Integer.parseInt(request.getParameter("restaurantId")));

        restaurant.setName(request.getParameter("name"));
        restaurant.setPhoneNumber(request.getParameter("phoneNumber"));
        restaurant.setAddress(request.getParameter("address"));
        restaurant.setCuisineType(request.getParameter("cuisineType"));
        restaurant.setImageUrl(request.getParameter("imageUrl"));
        restaurant.setRating(
                Double.parseDouble(request.getParameter("rating")));

        restaurantDAO.updateRestaurant(restaurant);

        response.sendRedirect("AdminRestaurantServlet");
    }
}