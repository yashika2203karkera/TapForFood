package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.MenuDAO;
import com.Tapforfood.daoimpl.MenuDAOImpl;
import com.Tapforfood.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/EditMenuServlet")
public class EditMenuServlet extends HttpServlet {

    private MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        Menu menu = menuDAO.getMenuById(id);

        request.setAttribute("menu", menu);

        request.getRequestDispatcher("editMenu.jsp")
               .forward(request, response);
    }
}