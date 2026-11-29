package com.nutritrack.service;

import com.nutritrack.entity.Food;
import com.nutritrack.repository.FoodRepository;
import org.springframework.stereotype.Service;
import java.text.Normalizer;
import java.util.List;
import java.util.Locale;

@Service
public class FoodSearchService {
    private final FoodRepository foods;
    public FoodSearchService(FoodRepository foods) { this.foods = foods; }

    public List<Food> search(String query, String diet, String category) {
        List<Food> result = query == null || query.isBlank() ? foods.findAll() : foods.findByNameContainingIgnoreCase(query.trim());
        if (diet != null && !diet.isBlank()) result = result.stream().filter(f -> norm(f.getDietaryCategory()).equals(norm(diet))).toList();
        if (category != null && !category.isBlank()) {
            String wanted = norm(category);
            result = result.stream().filter(f -> matchesCategory(norm(f.getCategory()), wanted)).toList();
        }
        return result;
    }

    private boolean matchesCategory(String actual, String wanted) {
        if (actual.equals(wanted)) return true;
        return (wanted.equals("FRUITS") && actual.equals("FRUIT"))
            || (wanted.equals("SNACKS") && (actual.equals("SNACK") || actual.endsWith("_SNACK")))
            || (wanted.equals("VEGETABLES") && actual.equals("VEGETABLE"));
    }
    private String norm(String value) {
        if (value == null) return "";
        return Normalizer.normalize(value, Normalizer.Form.NFD).replaceAll("\\p{M}", "")
            .trim().toUpperCase(Locale.ROOT).replace('-', '_').replace(' ', '_');
    }
}
