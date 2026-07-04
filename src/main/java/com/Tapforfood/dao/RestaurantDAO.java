
package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.Restaurant;

public interface RestaurantDAO {

    List<Restaurant> getAllRestaurants();

    Restaurant getRestaurantById(int restaurantId);
    
    public int getRestaurantCount();
    
    boolean addRestaurant(Restaurant restaurant);
    boolean updateRestaurant(Restaurant restaurant);
    boolean deleteRestaurant(int restaurantId);

    double getAverageRating(int restaurantId);

    int getReviewCount(int restaurantId);
}