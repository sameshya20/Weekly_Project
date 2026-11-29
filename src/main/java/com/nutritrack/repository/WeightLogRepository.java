package com.nutritrack.repository;
import com.nutritrack.entity.*; import org.springframework.data.jpa.repository.JpaRepository; import java.util.List;
public interface WeightLogRepository extends JpaRepository<WeightLog,Long>{ List<WeightLog> findByUserOrderByLogDateDesc(AppUser user); List<WeightLog> findByUserAndLogDateBetweenOrderByLogDateAsc(AppUser user,java.time.LocalDate from,java.time.LocalDate to); }
