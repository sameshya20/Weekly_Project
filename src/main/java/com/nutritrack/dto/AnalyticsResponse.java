package com.nutritrack.dto;
import java.util.List;
public record AnalyticsResponse(List<ChartPoint> dailyCalories, List<ChartPoint> weeklyCalories,
                                double protein, double carbohydrates, double fat,
                                List<ChartPoint> weight, List<ChartPoint> water) { }
