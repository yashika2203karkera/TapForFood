package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.daoimpl.RestaurantDAOImpl;
import com.Tapforfood.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminRestaurantServlet")
public class AdminRestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();
    @Override
    public void init() {
        restaurantDAO = new RestaurantDAOImpl();
    }
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();

        System.out.println("Restaurants found: " + restaurants.size());

        for (Restaurant r : restaurants) {
            System.out.println(r.getName());
        }
        
        request.setAttribute("restaurants", restaurants);

        request.getRequestDispatcher("adminRestaurants.jsp")
               .forward(request, response);
    }
}