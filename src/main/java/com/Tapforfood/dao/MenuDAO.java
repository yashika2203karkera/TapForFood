
package com.Tapforfood.dao;

import java.util.List;
import com.Tapforfood.model.Menu;

public interface MenuDAO {

    List<Menu> getMenuByRestaurant(int restaurantId);

    Menu getMenuById(int menuItemId);

    int getMenuCount();

    List<Menu> getAllMenuItems();

    boolean addMenu(Menu menu);

    boolean updateMenu(Menu menu);
    
    boolean deleteMenu(int menuItemId);

}