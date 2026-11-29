# NutriTrack

NutriTrack is a Spring Boot 3 / Java 17 nutrition planning starter application with Thymeleaf, Spring Security, JPA, and MySQL.

## Requirements

- JDK 17 or newer
- Maven 3.6+
- MySQL 8.0+ (or a compatible MySQL server)

## Run locally

1. Create the database in MySQL Workbench:

   ```sql
   CREATE DATABASE nutritrack CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Set the database credentials for your terminal session (PowerShell). The application requires the username and password from the environment and does not contain committed database credentials:

   ```powershell
   $env:DB_USERNAME = 'root'
   $env:DB_PASSWORD = 'your-mysql-password'
   # Optional when the server is not on localhost:3306
   $env:DB_URL = 'jdbc:mysql://localhost:3306/nutritrack?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Calcutta'
   ```

   The default JDBC URL points to `localhost:3306/nutritrack` and uses the Asia/Calcutta timezone. Override it with `DB_URL` if needed. Hibernate updates the existing schema with `ddl-auto=update`; existing meal and manual grocery records are retained. Ingredient and grocery-to-meal link tables are added automatically.

3. From the project folder:

   ```powershell
   mvn spring-boot:run
   ```

4. Open `http://localhost:8080`, create an account, then complete the profile at **My profile**. Sample Indian foods are seeded at first startup.

In VS Code, install the Extension Pack for Java and Spring Boot Extension Pack, open this folder, wait for Maven import, then run `NutriTrackApplication` from Spring Boot Dashboard or the Java main method. `mvn clean package` builds the application.

## Administrator account

Register a normal account through the UI. Then promote it in MySQL Workbench:

```sql
UPDATE app_users SET role = 'ADMIN' WHERE email = 'admin@example.com';
```

Sign out and back in for the new role to take effect. The `/admin` page is protected by the `ADMIN` role. Change the account password through the normal account credentials and do not expose the database to untrusted networks.

## Included workflows

- Account registration/login/logout with BCrypt and protected application routes
- Personal profile, BMI and estimated maintenance calories
- Meal logging and daily calorie totals
- Food search and nutrition catalog (admin additions/removals)
- Live food name, dietary preference, and category filters that can be combined
- Water intake logging and daily goal progress
- Weight check-ins and chart-based analytics
- Meal ingredient recipes and generated grocery checklists with combined quantities, source meal links, and purchased status
- Date-filtered calorie, macro, water, and weight charts sourced from the signed-in user's database records
- User-specific meal, water, weight, and grocery records

Administrators can maintain a food's recipe ingredients from `/admin`. Each ingredient quantity is entered per food serving. Grocery generation multiplies ingredient quantities by meal servings, combines matching ingredients (converting kg to g and litres to ml), and keeps manually added items separate when the generated list is refreshed.

Nutrition values are sample estimates, BMI is a screening measure, and calorie estimates are not medical prescriptions. The calorie goal form uses a configurable 1,200–5,000 kcal range and does not automatically prescribe a deficit.

## Smoke checklist

1. Register, sign in, sign out, and verify protected routes redirect to login.
2. Set a profile and verify dashboard calorie, macro, water, and weight values.
3. Combine a food name search, dietary preference, and category filter; verify clearing filters restores the catalog.
4. Add ingredients to foods in `/admin`, plan meals for a date, generate groceries for that date range, and verify ingredient totals combine and show their source meals.
5. Mark a generated item purchased, edit it, add a manual item, regenerate, and verify manual items remain.
6. Add meal, water, and weight entries and check each analytics chart with different date ranges.
7. Promote a test account to ADMIN and check catalog/recipe management.

