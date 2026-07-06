package com.fooddelivery.api.repository;

import com.fooddelivery.api.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    // Get all menu items for a specific restaurant
    // Spring generates: SELECT * FROM menu_items WHERE restaurant_id = ?
    List<MenuItem> findByRestaurantId(Long restaurantId);

}