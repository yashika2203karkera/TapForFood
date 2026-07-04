
package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.Menu;

public interface MenuDAO {

    List<Menu> getMenuByRestaurantId(int restaurantId);

    Menu getMenuById(int menuItemId);
    

}