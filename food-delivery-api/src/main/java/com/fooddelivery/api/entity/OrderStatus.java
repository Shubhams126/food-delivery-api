package com.fooddelivery.api.entity;

// Enum means a fixed set of values - order can ONLY be one of these stages
// Can't accidentally set status to "Cooking" or "Done" - only these exact values allowed
public enum OrderStatus {
    PLACED,
    CONFIRMED,
    PREPARING,
    OUT_FOR_DELIVERY,
    DELIVERED
}