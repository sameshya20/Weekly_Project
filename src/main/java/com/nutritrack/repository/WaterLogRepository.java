package com.nutritrack.repository;
import com.nutritrack.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.time.LocalDate; import java.util.List;
public interface WaterLogRepository extends JpaRepository<WaterLog,Long>{ List<WaterLog> findByUserAndLogDateOrderByCreatedAtDesc(AppUser user,LocalDate date); List<WaterLog> findByUserOrderByLogDateDesc(AppUser user); List<WaterLog> findByUserAndLogDateBetweenOrderByLogDateAsc(AppUser user,LocalDate from,LocalDate to); }
