package com.nutritrack.service;

import com.nutritrack.dto.*;
import com.nutritrack.entity.*;
import com.nutritrack.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

@Service
public class AnalyticsService {
    private static final DateTimeFormatter LABEL = DateTimeFormatter.ofPattern("MMM d");
    private final MealRepository meals; private final WeightLogRepository weights; private final WaterLogRepository water;
    public AnalyticsService(MealRepository meals, WeightLogRepository weights, WaterLogRepository water) { this.meals=meals; this.weights=weights; this.water=water; }

    public AnalyticsResponse load(AppUser user, LocalDate from, LocalDate to) {
        if (from.isAfter(to) || java.time.temporal.ChronoUnit.DAYS.between(from, to) > 366) throw new IllegalArgumentException("Select a date range of up to 367 days.");
        List<Meal> rows=meals.findByUserAndMealDateBetweenOrderByMealDateAsc(user,from,to);
        Map<LocalDate,Double> calories=new HashMap<>(); double protein=0,carbs=0,fat=0;
        Map<String,Double> dayMeals=new LinkedHashMap<>();
        for(Meal meal:rows){double servings=meal.getServings();double kcal=meal.getFood().getCalories()*servings;
            calories.merge(meal.getMealDate(),kcal,Double::sum); protein+=meal.getFood().getProtein()*servings;
            carbs+=meal.getFood().getCarbohydrates()*servings; fat+=meal.getFood().getFat()*servings;
            if(meal.getMealDate().equals(to))dayMeals.merge(meal.getCategory(),kcal,Double::sum);
        }
        List<ChartPoint> weekly=new ArrayList<>(); for(LocalDate day=from;!day.isAfter(to);day=day.plusDays(1))weekly.add(new ChartPoint(day.format(LABEL),calories.getOrDefault(day,0d)));
        List<ChartPoint> daily=dayMeals.entrySet().stream().map(e->new ChartPoint(e.getKey(),e.getValue())).toList();
        List<ChartPoint> weight=weights.findByUserAndLogDateBetweenOrderByLogDateAsc(user,from,to).stream().map(x->new ChartPoint(x.getLogDate().format(LABEL),x.getWeightKg())).toList();
        Map<LocalDate,Integer> waterByDay=new HashMap<>(); water.findByUserAndLogDateBetweenOrderByLogDateAsc(user,from,to).forEach(x->waterByDay.merge(x.getLogDate(),x.getAmountMl(),Integer::sum));
        List<ChartPoint> waterPoints=new ArrayList<>();for(LocalDate day=from;!day.isAfter(to);day=day.plusDays(1))waterPoints.add(new ChartPoint(day.format(LABEL),waterByDay.getOrDefault(day,0)));
        return new AnalyticsResponse(daily,weekly,protein,carbs,fat,weight,waterPoints);
    }
}
