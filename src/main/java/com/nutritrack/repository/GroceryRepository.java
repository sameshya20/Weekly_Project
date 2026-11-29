package com.nutritrack.repository;
import com.nutritrack.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import org.springframework.data.jpa.repository.EntityGraph; import java.util.List;
public interface GroceryRepository extends JpaRepository<GroceryItem,Long>{ @EntityGraph(attributePaths={"sourceMeals","sourceMeals.food"}) List<GroceryItem> findByUserOrderByCategoryAscNameAsc(AppUser user); void deleteByUserAndGeneratedTrue(AppUser user); }
