package com.gms.workoutservice.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Map;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Workout {
	
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   
   @NotNull(message = "User ID is required")
   @Column(nullable = false)
   private Long userId;
   
   @NotBlank(message = "Primary goal is required")
   @Column(nullable = false)
   private String primaryGoal; // e.g., Fat Loss, Muscle Gain
   
   @NotNull(message = "Target weight is required")
   private Double targetWeight;
   
   @NotNull(message = "Start date is required")
   private LocalDate startDate;
   
   @NotNull(message = "End date is required")
   private LocalDate endDate;
   
   @NotBlank(message = "Workout frequency is required")
   private String workoutFrequency; // e.g., "3 days/week"
   
   @NotBlank(message = "Workout duration per session is required")
   private String durationPerSession; // e.g., "1 hour 30 mins"
   
   @ElementCollection
   @CollectionTable(name = "exercise_routine", joinColumns = @JoinColumn(name = "workout_id"))
   @MapKeyColumn(name = "day")
   @Column(name = "exercise")
   private Map<String, String> exerciseRoutine; // e.g., {Monday: "Jump ropes, cycling"}
   
   @ElementCollection
   @CollectionTable(name = "meal_plan", joinColumns = @JoinColumn(name = "workout_id"))
   @MapKeyColumn(name = "day")
   @Column(name = "meal")
   private Map<String, String> mealPlan; // e.g., {Monday: "Eggs and toast"}
}