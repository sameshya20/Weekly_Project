package com.nutritrack.service;

import com.nutritrack.entity.*;
import com.nutritrack.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
public class GroceryGenerationService {
    private final MealRepository meals;
    private final FoodIngredientRepository ingredients;
    private final GroceryRepository groceries;

    public GroceryGenerationService(MealRepository meals, FoodIngredientRepository ingredients, GroceryRepository groceries) {
        this.meals = meals; this.ingredients = ingredients; this.groceries = groceries;
    }

    @Transactional
    public int regenerate(AppUser user, LocalDate from, LocalDate to) {
        if (from.isAfter(to) || from.isBefore(LocalDate.now().minusYears(1)) || to.isAfter(LocalDate.now().plusMonths(1)))
            throw new IllegalArgumentException("Choose a valid meal plan date range.");
        List<Meal> planned = meals.findByUserAndMealDateBetweenOrderByMealDateAsc(user, from, to);
        groceries.deleteByUserAndGeneratedTrue(user);
        if (planned.isEmpty()) return 0;

        Map<Long, List<Meal>> mealsByFood = new HashMap<>();
        for (Meal meal : planned) mealsByFood.computeIfAbsent(meal.getFood().getId(), ignored -> new ArrayList<>()).add(meal);
        Map<String, CombinedIngredient> combined = new LinkedHashMap<>();
        for (FoodIngredient ingredient : ingredients.findByFoodIn(planned.stream().map(Meal::getFood).distinct().toList())) {
            for (Meal meal : mealsByFood.getOrDefault(ingredient.getFood().getId(), List.of())) {
                NormalizedAmount amount = normalize(ingredient.getQuantityPerServing() * meal.getServings(), ingredient.getUnit());
                String key = ingredient.getIngredientName().trim().toLowerCase(Locale.ROOT);
                String unitKey = key + "|" + amount.unit;
                CombinedIngredient item = combined.computeIfAbsent(unitKey, ignored -> new CombinedIngredient(ingredient.getIngredientName(), amount.unit, ingredient.getCategory()));
                item.amount += amount.value;
                item.meals.add(meal);
            }
        }
        for (CombinedIngredient ingredient : combined.values()) {
            GroceryItem item = new GroceryItem();
            item.setUser(user); item.setName(ingredient.name); item.setCategory(ingredient.category);
            item.setQuantity(format(ingredient.amount) + " " + ingredient.unit); item.setGenerated(true); item.setSourceMeals(ingredient.meals);
            groceries.save(item);
        }
        return combined.size();
    }

    private String format(double amount) { return BigDecimal.valueOf(amount).stripTrailingZeros().toPlainString(); }
    private NormalizedAmount normalize(double quantity, String rawUnit) {
        String unit=rawUnit.trim().toLowerCase(Locale.ROOT);
        return switch(unit) {
            case "kg", "kilogram", "kilograms" -> new NormalizedAmount("g", quantity * 1000);
            case "g", "gram", "grams" -> new NormalizedAmount("g", quantity);
            case "l", "liter", "litre", "liters", "litres" -> new NormalizedAmount("ml", quantity * 1000);
            case "ml", "milliliter", "millilitre", "milliliters", "millilitres" -> new NormalizedAmount("ml", quantity);
            case "piece", "pieces", "pc", "pcs", "each" -> new NormalizedAmount("piece", quantity);
            default -> new NormalizedAmount(unit, quantity);
        };
    }
    private record NormalizedAmount(String unit,double value) { }
    private static class CombinedIngredient {
        final String name, unit, category; double amount; final Set<Meal> meals = new HashSet<>();
        CombinedIngredient(String name, String unit, String category) { this.name = name; this.unit = unit; this.category = category; }
    }
}
