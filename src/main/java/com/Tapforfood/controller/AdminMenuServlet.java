package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.MenuDAO;
import com.Tapforfood.daoimpl.MenuDAOImpl;
import com.Tapforfood.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/AdminMenuServlet")
public class AdminMenuServlet extends HttpServlet {

    private MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Menu> menuList = menuDAO.getAllMenuItems();

        request.setAttribute("menuList", menuList);

        request.getRequestDispatcher("adminMenu.jsp")
               .forward(request, response);
    }
}