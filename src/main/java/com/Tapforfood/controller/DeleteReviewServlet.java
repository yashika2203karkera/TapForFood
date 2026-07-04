package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.ReviewDAO;
import com.Tapforfood.daoimpl.ReviewDAOImpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteReviewServlet")
public class DeleteReviewServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ReviewDAO reviewDAO = new ReviewDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int reviewId = Integer.parseInt(request.getParameter("id"));

        reviewDAO.deleteReview(reviewId);

        response.sendRedirect("AdminReviewServlet");
    }
}