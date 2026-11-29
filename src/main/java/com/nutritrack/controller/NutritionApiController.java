package com.nutritrack.controller;

import com.nutritrack.dto.*;
import com.nutritrack.service.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api")
public class NutritionApiController {
    private final FoodSearchService foodSearch; private final AccountService accounts; private final AnalyticsService analytics;
    public NutritionApiController(FoodSearchService foodSearch, AccountService accounts, AnalyticsService analytics) { this.foodSearch=foodSearch;this.accounts=accounts;this.analytics=analytics; }

    @GetMapping("/foods")
    public List<FoodView> foods(@RequestParam(required=false) String q,@RequestParam(required=false) String diet,@RequestParam(required=false) String category) {
        return foodSearch.search(q,diet,category).stream().map(FoodView::from).toList();
    }

    @GetMapping("/analytics")
    public AnalyticsResponse analytics(Authentication auth,
        @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
        @RequestParam(required=false) @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to) {
        LocalDate end=to==null?LocalDate.now():to; LocalDate start=from==null?end.minusDays(6):from;
        return analytics.load(accounts.byEmail(auth.getName()),start,end);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,String>> invalidRange(IllegalArgumentException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", ex.getMessage()));
    }
}
