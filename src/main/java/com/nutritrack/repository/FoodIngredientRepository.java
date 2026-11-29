package com.nutritrack.repository;

import com.nutritrack.entity.Food;
import com.nutritrack.entity.FoodIngredient;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FoodIngredientRepository extends JpaRepository<FoodIngredient, Long> {
    List<FoodIngredient> findByFoodIn(List<Food> foods);
    List<FoodIngredient> findByFoodOrderByIngredientName(Food food);
    boolean existsByFoodAndIngredientNameIgnoreCaseAndUnitIgnoreCase(Food food, String ingredientName, String unit);
}
