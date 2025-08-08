package com.example.demo.ServiceLayer;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entitys.Trainer;
import com.example.demo.Entitys.TrainerDto;
import com.example.demo.Entitys.UserDto;
import com.example.demo.ExceptionLayer.ResourceNotFoundException;
import com.example.demo.FeignClientLayer.UserClient;
import com.example.demo.RepositoryLayer.TrainerRepository;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class TrainerService {

    @Autowired
    private TrainerRepository trainerRepository;

    @Autowired
    private UserClient userClient;

    public Trainer addTrainerByUserId(Long userId, TrainerDto trainer1) {
        log.info("Attempting to add trainer for user ID: {}", userId);

        UserDto user = userClient.getByUserId(userId);
        if (user == null) {
            log.error("User not found with ID: {}", userId);
            throw new ResourceNotFoundException("User not found with ID: " + userId);
        }

        Trainer trainer = new Trainer();
        trainer.setUserId(user.getUserId());
        trainer.setName(user.getUsername());
        trainer.setEmail(user.getEmail());
        trainer.setSpecialization(trainer1.getSpecialization());
        trainer.setExperience(trainer1.getExperience());
        trainer.setAge(user.getAge());
        trainer.setPhoneNumber(user.getPhoneNumber());
        trainer.setGender(user.getGender());

        Trainer savedTrainer = trainerRepository.save(trainer);
        log.info("Trainer saved successfully with ID: {}", savedTrainer.getId());

        return savedTrainer;
    }

    public void deleteTrainer(Long id) {
        log.info("Attempting to delete trainer with ID: {}", id);
        if (!trainerRepository.existsById(id)) {
            log.error("Trainer not found with ID: {}", id);
            throw new ResourceNotFoundException("Trainer not found with ID: " + id);
        }
        trainerRepository.deleteById(id);
        log.info("Trainer deleted successfully with ID: {}", id);
    }

    public Trainer getTrainerById(Long id) {
        log.info("Fetching trainer with ID: {}", id);
        return trainerRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Trainer not found with ID: {}", id);
                    return new ResourceNotFoundException("Trainer not found with ID: " + id);
                });
    }
    
   

    public TrainerDto updateTrainerDetails(Long id, TrainerDto updatedTrainer) {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(id);
        if (optionalTrainer.isPresent()) {
            Trainer trainer = optionalTrainer.get();
            trainer.setSpecialization(updatedTrainer.getSpecialization());
            trainer.setExperience(updatedTrainer.getExperience());
            trainerRepository.save(trainer);

            return new TrainerDto(trainer.getSpecialization(),trainer.getExperience());
        }
        return null;
    }


    


    public List<Trainer> getAllTrainers() {
        log.info("Fetching all trainers");
        return trainerRepository.findAll();
    }
}
