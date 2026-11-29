package com.nutritrack.entity;
import jakarta.persistence.*; import java.util.HashSet; import java.util.Set;
@Entity @Table(name="grocery_items") public class GroceryItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user;
 @Column(nullable=false) private String name; private String category; private String quantity; private boolean purchased;
 @Column(name="generated_from_plan", nullable=false, columnDefinition="boolean default false") private boolean generated;
 @ManyToMany(fetch=FetchType.LAZY) @JoinTable(name="grocery_item_meals",joinColumns=@JoinColumn(name="grocery_item_id"),inverseJoinColumns=@JoinColumn(name="meal_id")) private Set<Meal> sourceMeals=new HashSet<>();
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getCategory(){return category;} public void setCategory(String v){category=v;} public String getQuantity(){return quantity;} public void setQuantity(String v){quantity=v;} public boolean isPurchased(){return purchased;} public void setPurchased(boolean v){purchased=v;} public boolean isGenerated(){return generated;} public void setGenerated(boolean v){generated=v;} public Set<Meal> getSourceMeals(){return sourceMeals;} public void setSourceMeals(Set<Meal> v){sourceMeals=v;}
}
