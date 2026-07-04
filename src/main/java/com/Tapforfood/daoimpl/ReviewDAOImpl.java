package com.Tapforfood.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Tapforfood.dao.ReviewDAO;
import com.Tapforfood.model.Review;
import com.Tapforfood.util.DBConnection;

public class ReviewDAOImpl implements ReviewDAO {

    @Override
    public List<Review> getAllReviews() {

        List<Review> reviews = new ArrayList<>();

        String sql = "SELECT * FROM reviews ORDER BY review_id DESC";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                Review review = new Review();

                review.setReviewId(rs.getInt("review_id"));
                review.setUserId(rs.getInt("user_id"));
                review.setMenuItemId(rs.getInt("menu_item_id"));
                review.setRating(rs.getInt("rating"));
                review.setComment(rs.getString("comment"));

                reviews.add(review);
                System.out.println(
                	    "Review: " +
                	    rs.getInt("review_id") +
                	    " Menu: " +
                	    rs.getInt("menu_item_id")
                	);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return reviews;
    }

    @Override
    public boolean deleteReview(int reviewId) {

        String sql = "DELETE FROM reviews WHERE review_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, reviewId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    @Override
    public int getReviewCount() {

        int count = 0;

        String sql = "SELECT COUNT(*) FROM reviews";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    @Override
    public boolean addReview(Review review) {

        String sql = "INSERT INTO reviews(user_id, menu_item_id, rating, comment) VALUES(?,?,?,?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, review.getUserId());
            ps.setInt(2, review.getMenuItemId());
            ps.setInt(3, review.getRating());
            ps.setString(4, review.getComment());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}