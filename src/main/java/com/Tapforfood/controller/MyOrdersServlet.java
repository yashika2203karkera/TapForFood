package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.OrderDAO;
import com.Tapforfood.daoimpl.OrderDAOImpl;
import com.Tapforfood.model.Order;
import com.Tapforfood.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/MyOrdersServlet")
public class MyOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private OrderDAO orderDAO = new OrderDAOImpl();

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("loggedInUser");

        if(user == null){

            response.sendRedirect("login.jsp");
            return;
        }

        List<Order> orders =
                orderDAO.getOrdersByUser(user.getUserId());

        request.setAttribute("orders", orders);

        request.getRequestDispatcher("myOrders.jsp")
               .forward(request,response);

    }

}
