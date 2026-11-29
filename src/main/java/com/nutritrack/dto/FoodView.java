package com.nutritrack.dto;
import com.nutritrack.entity.Food;
public record FoodView(Long id,String name,String category,int calories,double protein,double carbohydrates,double fat,String servingSize,String dietaryCategory,String imageUrl) {
 public static FoodView from(Food f){return new FoodView(f.getId(),f.getName(),f.getCategory(),f.getCalories(),f.getProtein(),f.getCarbohydrates(),f.getFat(),f.getServingSize(),f.getDietaryCategory(),f.getImageUrl());}
}
