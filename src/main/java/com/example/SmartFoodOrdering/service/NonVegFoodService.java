
package com.example.SmartFoodOrdering.service;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@Lazy
public class NonVegFoodService implements FoodService {

    public NonVegFoodService() {
        System.out.println("NonVegFoodService Bean Initialized");
    }

    @Override
    public Map<String, Object> getFoodDetails() {

        return Map.of(
                "foodType", "Non-Vegetarian",
                "foodName", "Chicken Biryani",
                "price", 250,
                "availability", "Available");
    }
}
