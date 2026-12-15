
package com.example.SmartFoodOrdering.controller;

import com.example.SmartFoodOrdering.service.FoodService;
import com.example.SmartFoodOrdering.service.FoodRecommendationService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class FoodController {

    private final FoodService defaultFoodService;
    private final FoodService vegFoodService;
    private final FoodService nonVegFoodService;
    private final FoodRecommendationService recommendationService;

    @Autowired
    public FoodController(
            FoodService defaultFoodService,

            @Qualifier("vegFoodService") FoodService vegFoodService,

            @Lazy @Qualifier("nonVegFoodService") FoodService nonVegFoodService,

            FoodRecommendationService recommendationService) {

        this.defaultFoodService = defaultFoodService;
        this.vegFoodService = vegFoodService;
        this.nonVegFoodService = nonVegFoodService;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/food/default")
    public Map<String, Object> getDefaultFood() {
        return defaultFoodService.getFoodDetails();
    }

    @GetMapping("/food/veg")
    public Map<String, Object> getVegFood() {
        return vegFoodService.getFoodDetails();
    }

    @GetMapping("/food/nonveg")
    public Map<String, Object> getNonVegFood() {
        return nonVegFoodService.getFoodDetails();
    }

    @GetMapping("/food/recommendation")
    public Map<String, Object> getRecommendation() {
        return recommendationService.getRecommendation();
    }
}
