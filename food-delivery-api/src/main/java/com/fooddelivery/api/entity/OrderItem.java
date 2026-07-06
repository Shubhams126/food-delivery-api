package com.fooddelivery.api.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "order_item_seq")
    @SequenceGenerator(name = "order_item_seq", sequenceName = "order_item_seq", allocationSize = 1)
    private Long id;

    private Integer quantity;

    // ===== THIS IS THE PRICE SNAPSHOT FEATURE FROM YOUR RESUME =====
    // Instead of linking to MenuItem's live price, we store the price
    // at the exact moment the order was placed.
    // So even if the restaurant changes the price later,
    // this order always shows what the customer actually paid.
    private Double priceAtOrderTime;

    private String itemName;
    // storing item name too, so even if menu item is deleted later,
    // the order history still shows what was ordered

    // Many order items belong to one order
    @ManyToOne
    @JoinColumn(name = "order_id")
    private Order order;

    // Many order items link to one menu item
    @ManyToOne
    @JoinColumn(name = "menu_item_id")
    private MenuItem menuItem;

    public OrderItem() {}

    public OrderItem(Long id, Integer quantity, Double priceAtOrderTime, String itemName, Order order, MenuItem menuItem) {
        this.id = id;
        this.quantity = quantity;
        this.priceAtOrderTime = priceAtOrderTime;
        this.itemName = itemName;
        this.order = order;
        this.menuItem = menuItem;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getPriceAtOrderTime() { return priceAtOrderTime; }
    public void setPriceAtOrderTime(Double priceAtOrderTime) { this.priceAtOrderTime = priceAtOrderTime; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public MenuItem getMenuItem() { return menuItem; }
    public void setMenuItem(MenuItem menuItem) { this.menuItem = menuItem; }

}