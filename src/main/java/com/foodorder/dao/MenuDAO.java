
package com.foodorder.dao;

import java.util.List;
import com.foodorder.model.Menu;

/*
 * DAO Interface for Menu Module
 */

public interface MenuDAO {

    // Add a menu item
    int addMenu(Menu menu);

    // Get one menu item using menu id
    Menu getMenuById(int menuId);

    // Get all menu items
    List<Menu> getAllMenus();

    // Get menu items of a particular restaurant
    List<Menu> getMenuByRestaurant(int restaurantId);

    // Update menu
    int updateMenu(Menu menu);

    // Delete menu
    int deleteMenu(int menuId);

}