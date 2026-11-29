package com.nutritrack.service;

import com.nutritrack.entity.Food;
import com.nutritrack.entity.FoodIngredient;
import com.nutritrack.repository.FoodIngredientRepository;
import com.nutritrack.repository.FoodRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;
import java.util.Map;

@Configuration
public class DemoData {
    @Bean CommandLineRunner seedFoods(FoodRepository foods, FoodIngredientRepository ingredients) {
        return args -> {
            if (foods.count() == 0) {
                foods.saveAll(List.of(
                    new Food("Idli (2 pieces)","Breakfast",140,4,28,1,"2 pieces","VEGETARIAN"),
                    new Food("Masala dosa","Breakfast",280,6,40,10,"1 medium","VEGETARIAN"),
                    new Food("Oats porridge","Breakfast",220,8,34,6,"1 bowl","VEGETARIAN"),
                    new Food("Chapati","Lunch",120,4,22,3,"1 piece","VEGETARIAN"),
                    new Food("Steamed rice","Lunch",205,4,45,0.5,"1 cup","VEGETARIAN"),
                    new Food("Sambar","Lunch",110,6,16,3,"1 cup","VEGETARIAN"),
                    new Food("Curd","Dairy",100,5,7,5,"150 g","VEGETARIAN"),
                    new Food("Paneer bhurji","Protein",260,18,8,18,"150 g","VEGETARIAN"),
                    new Food("Dal tadka","Protein",190,12,26,5,"1 cup","VEGETARIAN"),
                    new Food("Boiled eggs","Protein",156,13,1,11,"2 eggs","EGGETARIAN"),
                    new Food("Grilled chicken","Protein",220,40,0,6,"120 g","NON_VEGETARIAN"),
                    new Food("Banana","Fruits",105,1,27,0.4,"1 medium","VEGAN"),
                    new Food("Mixed nuts","Snacks",170,6,6,15,"30 g","VEGAN")
                ));
            }
            Map<String,String> categories=Map.ofEntries(Map.entry("Chapati","Lunch"),Map.entry("Steamed rice","Lunch"),Map.entry("Sambar","Lunch"),Map.entry("Banana","Fruits"),Map.entry("Mixed nuts","Snacks"));
            categories.forEach((name,category)->foods.findFirstByNameIgnoreCase(name).ifPresent(food->{food.setCategory(category);foods.save(food);}));

            Map<String,List<Seed>> recipes=Map.ofEntries(
                Map.entry("Idli (2 pieces)",List.of(new Seed("Idli batter",100,"g","Grains"))),
                Map.entry("Masala dosa",List.of(new Seed("Dosa batter",150,"g","Grains"),new Seed("Potato",100,"g","Vegetables"))),
                Map.entry("Oats porridge",List.of(new Seed("Rolled oats",50,"g","Grains"),new Seed("Milk",200,"ml","Dairy"))),
                Map.entry("Chapati",List.of(new Seed("Whole wheat flour",40,"g","Grains"))),
                Map.entry("Steamed rice",List.of(new Seed("Rice",75,"g","Grains"))),
                Map.entry("Sambar",List.of(new Seed("Toor dal",30,"g","Protein"),new Seed("Mixed vegetables",80,"g","Vegetables"))),
                Map.entry("Curd",List.of(new Seed("Curd",150,"g","Dairy"))),
                Map.entry("Paneer bhurji",List.of(new Seed("Paneer",150,"g","Dairy"),new Seed("Onion",50,"g","Vegetables"))),
                Map.entry("Dal tadka",List.of(new Seed("Lentils",60,"g","Protein"))),
                Map.entry("Boiled eggs",List.of(new Seed("Eggs",2,"piece","Protein"))),
                Map.entry("Grilled chicken",List.of(new Seed("Chicken",120,"g","Protein"))),
                Map.entry("Banana",List.of(new Seed("Bananas",1,"piece","Fruits"))),
                Map.entry("Mixed nuts",List.of(new Seed("Mixed nuts",30,"g","Snacks")))
            );
            recipes.forEach((foodName,items)->foods.findFirstByNameIgnoreCase(foodName).ifPresent(food->{
                for(Seed seed:items) if(!ingredients.existsByFoodAndIngredientNameIgnoreCaseAndUnitIgnoreCase(food,seed.name,seed.unit))
                    ingredients.save(new FoodIngredient(food,seed.name,seed.quantity,seed.unit,seed.category));
            }));
        };
    }
    private record Seed(String name,double quantity,String unit,String category) {}
}
