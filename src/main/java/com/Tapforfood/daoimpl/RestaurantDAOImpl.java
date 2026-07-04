
package com.Tapforfood.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.Tapforfood.dao.RestaurantDAO;
import com.Tapforfood.model.Restaurant;
import com.Tapforfood.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    @Override
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> restaurants = new ArrayList<>();

        String sql = "SELECT * FROM restaurants WHERE is_active = 1";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                Restaurant restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setName(rs.getString("name"));
                restaurant.setPhoneNumber(rs.getString("phone_number"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setImageUrl(rs.getString("image_url"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setActive(rs.getBoolean("is_active"));

                restaurant.setAverageRating(
                	    getAverageRating(restaurant.getRestaurantId()));

                	restaurant.setReviewCount(
                	    getReviewCount(restaurant.getRestaurantId()));
                	
                restaurants.add(restaurant);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurants;
    }
    
    @Override
    public int getRestaurantCount() {

        int count = 0;

        String sql = "SELECT COUNT(*) FROM restaurants";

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
    public boolean addRestaurant(Restaurant restaurant) {

        String sql = "INSERT INTO restaurants(name, cuisine_type, address, phone_number, rating, image_url) VALUES (?, ?, ?, ?, ?, ?)";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, restaurant.getName());
            ps.setString(2, restaurant.getCuisineType());
            ps.setString(3, restaurant.getAddress());
            ps.setString(4, restaurant.getPhoneNumber());
            ps.setDouble(5, restaurant.getRating());
            ps.setString(6, restaurant.getImageUrl());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean updateRestaurant(Restaurant restaurant) {

        String sql = "UPDATE restaurants SET name=?, phone_number=?, address=?, cuisine_type=?, image_url=?, rating=? WHERE restaurant_id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, restaurant.getName());
            ps.setString(2, restaurant.getPhoneNumber());
            ps.setString(3, restaurant.getAddress());
            ps.setString(4, restaurant.getCuisineType());
            ps.setString(5, restaurant.getImageUrl());
            ps.setDouble(6, restaurant.getRating());
            ps.setInt(7, restaurant.getRestaurantId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    
    @Override
    public Restaurant getRestaurantById(int restaurantId) {

        Restaurant restaurant = null;

        String sql = "SELECT * FROM restaurants WHERE restaurant_id=?";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                restaurant = new Restaurant();

                restaurant.setRestaurantId(rs.getInt("restaurant_id"));
                restaurant.setName(rs.getString("name"));
                restaurant.setPhoneNumber(rs.getString("phone_number"));
                restaurant.setAddress(rs.getString("address"));
                restaurant.setCuisineType(rs.getString("cuisine_type"));
                restaurant.setImageUrl(rs.getString("image_url"));
                restaurant.setRating(rs.getDouble("rating"));
                restaurant.setActive(rs.getBoolean("is_active"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return restaurant;
    }
    
    @Override
    public boolean deleteRestaurant(int restaurantId) {

        String sql = "DELETE FROM restaurants WHERE restaurant_id=?";

        try(
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ){

            ps.setInt(1, restaurantId);

            return ps.executeUpdate() > 0;

        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
    @Override
    public double getAverageRating(int restaurantId) {

        double rating = 0;

        String sql =
            "SELECT AVG(r.rating) " +
            "FROM reviews r " +
            "JOIN menu m ON r.menu_item_id = m.menu_item_id " +
            "WHERE m.restaurant_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                rating = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return rating;
    }
    @Override
    public int getReviewCount(int restaurantId) {

        int count = 0;

        String sql =
            "SELECT COUNT(*) " +
            "FROM reviews r " +
            "JOIN menu m ON r.menu_item_id = m.menu_item_id " +
            "WHERE m.restaurant_id = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}