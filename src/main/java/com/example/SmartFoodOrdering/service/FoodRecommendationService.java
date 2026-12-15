
package com.example.SmartFoodOrdering.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class FoodRecommendationService {

    private final FoodService foodService;

    @Autowired
    public FoodRecommendationService(
            @Qualifier("vegFoodService") FoodService foodService) {

        this.foodService = foodService;
    }

    public Map<String, Object> getRecommendation() {
        return foodService.getFoodDetails();
    }
}
