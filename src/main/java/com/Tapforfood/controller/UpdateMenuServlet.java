package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.MenuDAO;
import com.Tapforfood.daoimpl.MenuDAOImpl;
import com.Tapforfood.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateMenuServlet")
public class UpdateMenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Menu menu = new Menu();

        menu.setMenuItemId(
                Integer.parseInt(request.getParameter("menuItemId")));

        menu.setRestaurantId(
                Integer.parseInt(request.getParameter("restaurantId")));

        menu.setName(request.getParameter("name"));

        menu.setDescription(request.getParameter("description"));

        menu.setPrice(
                Double.parseDouble(request.getParameter("price")));

        menu.setImageUrl(request.getParameter("imageUrl"));

        menu.setAvailable(
                Boolean.parseBoolean(request.getParameter("available")));

        boolean updated = menuDAO.updateMenu(menu);

        if (updated) {

            response.sendRedirect("AdminMenuServlet");

        } else {

            response.getWriter().println("Menu Update Failed!");

        }
    }
}