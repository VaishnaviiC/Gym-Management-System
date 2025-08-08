package com.gms.workoutservice.Repository;

import com.gms.workoutservice.Entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
   Optional<Workout> findByUserId(Long userId);
   boolean existsByUserId(Long userId);
}