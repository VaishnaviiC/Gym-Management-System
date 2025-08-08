package com.gms.workoutservice.Service;
import com.gms.workoutservice.Dto.WorkoutRequest;
import com.gms.workoutservice.Entity.Workout;
public interface WorkoutService {
   Workout createWorkout(WorkoutRequest request);
   Workout getWorkoutByUserId(Long userId);
   Workout updateWorkout(Long userId, WorkoutRequest request);
   void deleteWorkout(Long userId);
}