package com.nutritrack.entity;
import jakarta.persistence.*;
@Entity @Table(name="foods")
public class Food {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name; private String category; private int calories; private double protein; private double carbohydrates; private double fat; private String servingSize; private String imageUrl; private String dietaryCategory;
 public Food(){} public Food(String n,String c,int kcal,double p,double carbs,double f,String serving,String diet){name=n;category=c;calories=kcal;protein=p;carbohydrates=carbs;fat=f;servingSize=serving;dietaryCategory=diet;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public int getCalories(){return calories;} public void setCalories(int v){calories=v;} public double getProtein(){return protein;} public void setProtein(double v){protein=v;} public double getCarbohydrates(){return carbohydrates;} public void setCarbohydrates(double v){carbohydrates=v;} public double getFat(){return fat;} public void setFat(double v){fat=v;} public String getServingSize(){return servingSize;} public void setServingSize(String v){servingSize=v;} public String getImageUrl(){return imageUrl;} public void setImageUrl(String v){imageUrl=v;} public String getDietaryCategory(){return dietaryCategory;} public void setDietaryCategory(String v){dietaryCategory=v;}
}
