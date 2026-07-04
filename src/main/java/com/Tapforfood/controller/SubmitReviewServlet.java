package com.Tapforfood.controller;

import java.io.IOException;

import com.Tapforfood.dao.ReviewDAO;
import com.Tapforfood.daoimpl.ReviewDAOImpl;
import com.Tapforfood.model.Review;
import com.Tapforfood.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/SubmitReviewServlet")
public class SubmitReviewServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private ReviewDAO reviewDAO = new ReviewDAOImpl();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("loggedInUser") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        User user = (User) session.getAttribute("loggedInUser");

        int userId = user.getUserId();

        int menuItemId = Integer.parseInt(request.getParameter("menuItemId"));
        int rating = Integer.parseInt(request.getParameter("rating"));
        String comment = request.getParameter("comment");

        Review review = new Review();

        review.setUserId(userId);
        review.setMenuItemId(menuItemId);
        review.setRating(rating);
        review.setComment(comment);

        boolean success = reviewDAO.addReview(review);

        if (success) {
            response.sendRedirect("MyOrdersServlet");
        } else {
            response.sendRedirect("review.jsp?error=1&menuItemId=" + menuItemId);
        }
    }
}