package com.nutritrack.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "food_ingredients", uniqueConstraints = @UniqueConstraint(columnNames = {"food_id", "ingredient_name", "unit"}))
public class FoodIngredient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional = false, fetch = FetchType.LAZY) @JoinColumn(name = "food_id", nullable = false) private Food food;
    @Column(name = "ingredient_name", nullable = false, length = 120) private String ingredientName;
    @Column(nullable = false, length = 24) private String unit;
    @Column(nullable = false) private double quantityPerServing;
    @Column(nullable = false, length = 40) private String category;

    protected FoodIngredient() {}
    public FoodIngredient(Food food, String name, double quantity, String unit, String category) {
        this.food = food; this.ingredientName = name; this.quantityPerServing = quantity; this.unit = unit; this.category = category;
    }
    public Long getId() { return id; }
    public Food getFood() { return food; }
    public String getIngredientName() { return ingredientName; }
    public String getUnit() { return unit; }
    public double getQuantityPerServing() { return quantityPerServing; }
    public String getCategory() { return category; }
}
