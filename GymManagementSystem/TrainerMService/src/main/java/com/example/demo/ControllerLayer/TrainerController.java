package com.example.demo.ControllerLayer;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entitys.Trainer;
import com.example.demo.Entitys.TrainerDto;
import com.example.demo.ServiceLayer.TrainerService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/trainer")
@CrossOrigin("http://localhost:4200")
public class TrainerController {

    @Autowired
    private TrainerService trainerService;
    
    
    @PostMapping("/admin/add/{userId}")
    @CircuitBreaker(name="TRAINERMSERVICE",fallbackMethod="userfallback")
    public ResponseEntity<Trainer> addTrainerByUserId(@PathVariable Long userId,@RequestBody TrainerDto trainer) {
        return ResponseEntity.ok(trainerService.addTrainerByUserId(userId, trainer));
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<String> deleteTrainer(@PathVariable Long id) {
        trainerService.deleteTrainer(id);
        return ResponseEntity.ok("Deleted Successfully");
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<Trainer> getTrainer(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.getTrainerById(id));
    }
    
  

        @PutMapping("/admin/update/{id}")
        public ResponseEntity<TrainerDto> updateTrainer(@PathVariable Long id, @RequestBody TrainerDto updatedTrainer) {
            TrainerDto result = trainerService.updateTrainerDetails(id, updatedTrainer);
            if (result != null) {
                return ResponseEntity.ok(result);
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        }

    

    
    @GetMapping("/member-admin/all")
    public ResponseEntity<List<Trainer>> getAllTrainers() {
    	System.out.println("All trainers");
        return ResponseEntity.ok(trainerService.getAllTrainers());
    }
    
    
    //fallbackmethod
    public ResponseEntity<Trainer> userfallback(Long userId, TrainerDto trainer, Throwable t) {
        
        System.err.println("Fallback triggered for addTrainerByUserId. Reason: " + t.getMessage());

        
        Trainer fallbackTrainer = new Trainer();
        fallbackTrainer.setId(0L);
        fallbackTrainer.setName("Unavailable");
        fallbackTrainer.setSpecialization("Service temporarily unavailable");

        return ResponseEntity.ok(fallbackTrainer);
    }

    
}
