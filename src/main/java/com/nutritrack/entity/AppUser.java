package com.nutritrack.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="app_users")
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String name;
    @Column(nullable=false, unique=true) private String email;
    @Column(nullable=false) private String password;
    @Column(nullable=false) private String role="USER";
    private Integer age; private String gender; private Double heightCm; private Double currentWeight; private Double targetWeight;
    private String activityLevel="MODERATELY_ACTIVE"; private String dietaryPreference="VEGETARIAN"; private String fitnessGoal="GENERAL_FITNESS";
    private Integer calorieGoal; private Integer waterGoal=2000;
    @Column(nullable=false, updatable=false) private LocalDateTime createdAt=LocalDateTime.now();
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v==null?null:v.toLowerCase().trim();}
    public String getPassword(){return password;} public void setPassword(String v){password=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
    public Integer getAge(){return age;} public void setAge(Integer v){age=v;} public String getGender(){return gender;} public void setGender(String v){gender=v;}
    public Double getHeightCm(){return heightCm;} public void setHeightCm(Double v){heightCm=v;} public Double getCurrentWeight(){return currentWeight;} public void setCurrentWeight(Double v){currentWeight=v;}
    public Double getTargetWeight(){return targetWeight;} public void setTargetWeight(Double v){targetWeight=v;} public String getActivityLevel(){return activityLevel;} public void setActivityLevel(String v){activityLevel=v;}
    public String getDietaryPreference(){return dietaryPreference;} public void setDietaryPreference(String v){dietaryPreference=v;} public String getFitnessGoal(){return fitnessGoal;} public void setFitnessGoal(String v){fitnessGoal=v;}
    public Integer getCalorieGoal(){return calorieGoal;} public void setCalorieGoal(Integer v){calorieGoal=v;} public Integer getWaterGoal(){return waterGoal;} public void setWaterGoal(Integer v){waterGoal=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
}
