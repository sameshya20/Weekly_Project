package com.nutritrack.entity;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="meals")
public class Meal {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user; @ManyToOne(optional=false) private Food food;
 @Column(nullable=false) private String category; @Column(nullable=false) private LocalDate mealDate=LocalDate.now(); private double servings=1;
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;} public Food getFood(){return food;} public void setFood(Food v){food=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public LocalDate getMealDate(){return mealDate;} public void setMealDate(LocalDate v){mealDate=v;} public double getServings(){return servings;} public void setServings(double v){servings=v;}
}
