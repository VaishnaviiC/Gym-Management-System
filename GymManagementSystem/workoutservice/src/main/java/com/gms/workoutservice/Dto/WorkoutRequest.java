package com.gms.workoutservice.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WorkoutRequest {
	
   @NotNull(message = "User ID is required")
   private Long userId;
   
   @NotBlank(message = "Primary goal is required")
   private String primaryGoal;
   
   @NotNull(message = "Target weight is required")
   private Double targetWeight;
   
   @NotNull(message = "Start date is required")
   private LocalDate startDate;
   
   @NotNull(message = "End date is required")
   private LocalDate endDate;
   
   @NotBlank(message = "Workout frequency is required")
   private String workoutFrequency;
   
   @NotBlank(message = "Workout duration per session is required")
   private String durationPerSession;
   
   @NotNull(message = "Exercise routine is required")
   private Map<String, String> exerciseRoutine;
   
   @NotNull(message = "Meal plan is required")
   private Map<String, String> mealPlan;
}