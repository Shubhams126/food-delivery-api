package com.fooddelivery.api.controller;

import com.fooddelivery.api.entity.MenuItem;
import com.fooddelivery.api.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/restaurants")
public class MenuItemController {

    private final MenuItemService menuItemService;

    @Autowired
    public MenuItemController(MenuItemService menuItemService) {
        this.menuItemService = menuItemService;
    }

    // Add menu item to a specific restaurant
    // URL: POST /api/restaurants/1/menu
    @PostMapping("/{restaurantId}/menu")
    public ResponseEntity<MenuItem> addMenuItem(@PathVariable Long restaurantId,
                                                @RequestBody MenuItem menuItem) {
        return new ResponseEntity<>(menuItemService.addMenuItem(restaurantId, menuItem), HttpStatus.CREATED);
    }

    // Get all menu items for a restaurant
    // URL: GET /api/restaurants/1/menu
    @GetMapping("/{restaurantId}/menu")
    public ResponseEntity<List<MenuItem>> getMenu(@PathVariable Long restaurantId) {
        return ResponseEntity.ok(menuItemService.getMenuByRestaurant(restaurantId));
    }

}