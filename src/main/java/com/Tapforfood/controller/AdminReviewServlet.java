package com.Tapforfood.controller;

import java.io.IOException;
import java.util.List;

import com.Tapforfood.dao.ReviewDAO;
import com.Tapforfood.daoimpl.ReviewDAOImpl;
import com.Tapforfood.model.Review;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/AdminReviewServlet")
public class AdminReviewServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ReviewDAO reviewDAO = new ReviewDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        List<Review> reviews = reviewDAO.getAllReviews();

        System.out.println("Reviews Found = " + reviews.size());
        
        request.setAttribute("reviews", reviews);

        request.getRequestDispatcher("adminReviews.jsp")
               .forward(request, response);
    }
}