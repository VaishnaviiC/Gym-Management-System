package com.gms.workoutservice.service;

import com.gms.workoutservice.Dto.WorkoutRequest;
import com.gms.workoutservice.Entity.Workout;
import com.gms.workoutservice.Exception.DuplicateResourceException;
import com.gms.workoutservice.Exception.ResourceNotFoundException;
import com.gms.workoutservice.Repository.WorkoutRepository;
import com.gms.workoutservice.Service.WorkoutServiceImpl;

import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.time.LocalDate;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WorkoutServiceImplTest {
	
   @Mock
   private WorkoutRepository repository;
   
   @InjectMocks
   private WorkoutServiceImpl service;
   
   public WorkoutServiceImplTest() {
       MockitoAnnotations.openMocks(this);
   }
   
   private WorkoutRequest getSampleRequest() {
       Map<String, String> mealPlan = Map.of("Monday", "Oats");
       Map<String, String> exerciseRoutine = Map.of("Monday", "Push-ups");
       return new WorkoutRequest(
               1L, "Fat Loss", 65.0,
               LocalDate.now(), LocalDate.now().plusDays(30),
               "3 days/week", "1 hour", mealPlan, exerciseRoutine
       );
   }
   
   private Workout getSampleWorkout() {
       Workout w = new Workout();
       w.setId(100L);
       w.setUserId(1L);
       w.setPrimaryGoal("Fat Loss");
       w.setTargetWeight(65.0);
       w.setStartDate(LocalDate.now());
       w.setEndDate(LocalDate.now().plusDays(30));
       w.setWorkoutFrequency("3 days/week");
       w.setDurationPerSession("1 hour");
       w.setMealPlan(Map.of("Monday", "Oats"));
       w.setExerciseRoutine(Map.of("Monday", "Push-ups"));
       return w;
   }
   
   @Test
   void testCreateWorkout_success() {
       WorkoutRequest request = getSampleRequest();
       when(repository.findByUserId(1L)).thenReturn(Optional.empty());
       when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);
       Workout result = service.createWorkout(request);
       assertEquals(request.getUserId(), result.getUserId());
       verify(repository, times(1)).save(any());
   }
   
   @Test
   void testCreateWorkout_duplicateUserId() {
       when(repository.findByUserId(1L)).thenReturn(Optional.of(getSampleWorkout()));
       assertThrows(DuplicateResourceException.class, () -> service.createWorkout(getSampleRequest()));
   }
   
   @Test
   void testGetWorkoutByUserId_found() {
       Workout workout = getSampleWorkout();
       when(repository.findByUserId(1L)).thenReturn(Optional.of(workout));
       Workout result = service.getWorkoutByUserId(1L);
       assertNotNull(result);
       assertEquals(1L, result.getUserId());
   }
   
   @Test
   void testGetWorkoutByUserId_notFound() {
       when(repository.findByUserId(1L)).thenReturn(Optional.empty());
       assertThrows(ResourceNotFoundException.class, () -> service.getWorkoutByUserId(1L));
   }
   
   @Test
   void testUpdateWorkout_success() {
       Workout existing = getSampleWorkout();
       when(repository.findByUserId(1L)).thenReturn(Optional.of(existing));
       when(repository.save(any())).thenAnswer(i -> i.getArguments()[0]);
       WorkoutRequest request = getSampleRequest();
       request.setPrimaryGoal("Muscle Gain");
       Workout result = service.updateWorkout(1L, request);
       assertEquals("Muscle Gain", result.getPrimaryGoal());
   }
   
   @Test
   void testDeleteWorkout_success() {
       Workout existing = getSampleWorkout();
       when(repository.findByUserId(1L)).thenReturn(Optional.of(existing));
       doNothing().when(repository).delete(existing);
       service.deleteWorkout(1L);
       verify(repository, times(1)).delete(existing);
   }
}