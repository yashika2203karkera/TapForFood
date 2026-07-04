
package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.Restaurant;

public interface RestaurantDAO {

    List<Restaurant> getAllRestaurants();

    Restaurant getRestaurantById(int restaurantId);

}