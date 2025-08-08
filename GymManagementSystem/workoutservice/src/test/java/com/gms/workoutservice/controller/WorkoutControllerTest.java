package com.gms.workoutservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;

import com.gms.workoutservice.Controller.WorkoutController;
import com.gms.workoutservice.Dto.WorkoutRequest;
import com.gms.workoutservice.Entity.Workout;
import com.gms.workoutservice.Exception.GlobalExceptionHandler;
import com.gms.workoutservice.Service.WorkoutService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WorkoutController.class)
@Import(GlobalExceptionHandler.class)
public class WorkoutControllerTest {
	
   @Autowired
   private MockMvc mockMvc;
   
   @MockBean
   private WorkoutService workoutService;
   
   @Autowired
   private ObjectMapper objectMapper;
   
   private Workout workout;
   
   private WorkoutRequest request;
   
   @BeforeEach
   public void setUp() {
       request = new WorkoutRequest();
       request.setUserId(1L);
       request.setPrimaryGoal("Muscle Gain");
       request.setTargetWeight(75.0);
       request.setStartDate(LocalDate.of(2025, 6, 1));
       request.setEndDate(LocalDate.of(2025, 7, 1));
       request.setWorkoutFrequency("4 days/week");
       request.setDurationPerSession("1 hour");
       request.setMealPlan(Map.of("Monday", "Chicken & Rice"));
       request.setExerciseRoutine(Map.of("Monday", "Push-ups, Pull-ups"));
       workout = new Workout(1L, request.getUserId(), request.getPrimaryGoal(), request.getTargetWeight(),
               request.getStartDate(), request.getEndDate(), request.getWorkoutFrequency(),
               request.getDurationPerSession(), request.getMealPlan(), request.getExerciseRoutine());
   }
   
   @Test
   public void testCreateWorkout() throws Exception {
       when(workoutService.createWorkout(any(WorkoutRequest.class))).thenReturn(workout);
       mockMvc.perform(post("/workouts/trainerAdmin/create")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(request)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.userId").value(1L))
               .andExpect(jsonPath("$.primaryGoal").value("Muscle Gain"));
       verify(workoutService, times(1)).createWorkout(any(WorkoutRequest.class));
   }
   
   @Test
   public void testGetWorkout() throws Exception {
       when(workoutService.getWorkoutByUserId(1L)).thenReturn(workout);
       mockMvc.perform(get("/workouts/user/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.userId").value(1L))
               .andExpect(jsonPath("$.primaryGoal").value("Muscle Gain"));
       verify(workoutService, times(1)).getWorkoutByUserId(1L);
   }
   
   @Test
   public void testUpdateWorkout() throws Exception {
       when(workoutService.updateWorkout(eq(1L), any(WorkoutRequest.class))).thenReturn(workout);
       mockMvc.perform(put("/workouts/trainerAdmin/1")
                       .contentType(MediaType.APPLICATION_JSON)
                       .content(objectMapper.writeValueAsString(request)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.userId").value(1L))
               .andExpect(jsonPath("$.primaryGoal").value("Muscle Gain"));
       verify(workoutService, times(1)).updateWorkout(eq(1L), any(WorkoutRequest.class));
   }
   
   @Test
   public void testDeleteWorkout() throws Exception {
       doNothing().when(workoutService).deleteWorkout(1L);
       mockMvc.perform(delete("/workouts/trainerAdmin/1"))
               .andExpect(status().isOk())
               .andExpect(content().string("Workout Plan deleted successfully!"));
       			
       verify(workoutService, times(1)).deleteWorkout(1L);
   }
}