package com.gms.workoutservice.Controller;

import com.gms.workoutservice.Dto.WorkoutRequest;
import com.gms.workoutservice.Entity.Workout;
import com.gms.workoutservice.Service.WorkoutService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/workouts")
@RequiredArgsConstructor
@CrossOrigin("http://localhost:4200")
public class WorkoutController {
	
   private final WorkoutService service;
   
   @PostMapping("/trainerAdmin/create")//access for trainer
   public ResponseEntity<Workout> create(@Valid @RequestBody WorkoutRequest request) {
       return ResponseEntity.ok(service.createWorkout(request));
   }
   
   //@PreAuthorize("hasRole('TRAINER') or hasRole('ADMIN')")
   @GetMapping("/user/{userId}")//member
   public ResponseEntity<Workout> get(@PathVariable Long userId) {
       return ResponseEntity.ok(service.getWorkoutByUserId(userId));
   }
   
   @PutMapping("/trainerAdmin/{userId}")  //trainer
   public ResponseEntity<Workout> update(@PathVariable Long userId, @Valid @RequestBody WorkoutRequest request) {
       return ResponseEntity.ok(service.updateWorkout(userId, request));
   }
   
   @DeleteMapping("/trainerAdmin/{userId}") //trainer
   public ResponseEntity<String> delete(@PathVariable Long userId) {
       service.deleteWorkout(userId);
       return ResponseEntity.ok("Workout Plan deleted successfully!");
   }
}