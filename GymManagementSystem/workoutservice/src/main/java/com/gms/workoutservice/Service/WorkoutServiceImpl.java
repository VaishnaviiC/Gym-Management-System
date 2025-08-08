package com.gms.workoutservice.Service;

import com.gms.workoutservice.Dto.WorkoutRequest;
import com.gms.workoutservice.Entity.Workout;
import com.gms.workoutservice.Exception.DuplicateResourceException;
import com.gms.workoutservice.Exception.ResourceNotFoundException;
import com.gms.workoutservice.Repository.WorkoutRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WorkoutServiceImpl implements WorkoutService {
	
   private final WorkoutRepository repository;
   
   @Override
   public Workout createWorkout(WorkoutRequest request) {
       log.info("Creating workout plan for userId: {}", request.getUserId());
       if (repository.findByUserId(request.getUserId()).isPresent()) {
           throw new DuplicateResourceException("Workout already exists for user ID: " + request.getUserId());
       }
   
       Workout workout = mapToEntity(request);
       Workout saved = repository.save(workout);
       log.info("Workout created with ID: {}", saved.getId());
       return saved;
   }
   
   @Override
   public Workout getWorkoutByUserId(Long userId) {
       log.info("Fetching workout for userId: {}", userId);
       return repository.findByUserId(userId)
               .orElseThrow(() -> new ResourceNotFoundException("Workout not found for user ID: " + userId));
   }
   
   @Override
   public Workout updateWorkout(Long userId, WorkoutRequest request) {
       log.info("Updating workout for userId: {}", userId);
       Workout existing = getWorkoutByUserId(userId);
       Workout updated = mapToEntity(request);
       updated.setId(existing.getId());
       Workout saved = repository.save(updated);
       log.info("Workout updated for userId: {}", userId);
       return saved;
   }
   
   @Override
   public void deleteWorkout(Long userId) {
       log.info("Deleting workout for userId: {}", userId);
       Workout existing = getWorkoutByUserId(userId);
       repository.delete(existing);
       log.info("Workout deleted for userId: {}", userId);
   }
   
   private Workout mapToEntity(WorkoutRequest request) {
       
	   Workout workout = new Workout();
       workout.setUserId(request.getUserId());
       workout.setPrimaryGoal(request.getPrimaryGoal());
       workout.setTargetWeight(request.getTargetWeight());
       workout.setStartDate(request.getStartDate());
       workout.setEndDate(request.getEndDate());
       workout.setWorkoutFrequency(request.getWorkoutFrequency());
       workout.setDurationPerSession(request.getDurationPerSession());
       workout.setMealPlan(request.getMealPlan());
       workout.setExerciseRoutine(request.getExerciseRoutine());
       return workout;
   }
}