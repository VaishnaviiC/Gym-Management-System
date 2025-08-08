package com.example.demo.trainertest;

import com.example.demo.Entitys.Trainer;
import com.example.demo.Entitys.TrainerDto;
import com.example.demo.Entitys.UserDto;
import com.example.demo.ExceptionLayer.ResourceNotFoundException;
import com.example.demo.FeignClientLayer.UserClient;
import com.example.demo.RepositoryLayer.TrainerRepository;
import com.example.demo.ServiceLayer.TrainerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TrainerServiceTest {

    @Mock
    private TrainerRepository trainerRepository;

    @Mock
    private UserClient userClient;

    @InjectMocks
    private TrainerService trainerService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddTrainerByUserId_Success() {
        Long userId = 1L;
        TrainerDto trainerDto = new TrainerDto();
        trainerDto.setSpecialization("Yoga");
        trainerDto.setExperience(5);

        UserDto userDto = new UserDto();
        userDto.setUserId(userId);
        userDto.setUsername("John");
        userDto.setEmail("john@example.com");
        userDto.setAge(30);
        userDto.setPhoneNumber("1234567890");
        userDto.setGender("Male");

        Trainer savedTrainer = new Trainer();
        savedTrainer.setId(100L);

        when(userClient.getByUserId(userId)).thenReturn(userDto);
        when(trainerRepository.save(any(Trainer.class))).thenReturn(savedTrainer);

        Trainer result = trainerService.addTrainerByUserId(userId, trainerDto);

        assertNotNull(result);
        assertEquals(100L, result.getId());
        verify(trainerRepository).save(any(Trainer.class));
    }

    @Test
    void testAddTrainerByUserId_UserNotFound() {
        Long userId = 1L;
        when(userClient.getByUserId(userId)).thenReturn(null);

        TrainerDto trainerDto = new TrainerDto();

        assertThrows(ResourceNotFoundException.class, () -> {
            trainerService.addTrainerByUserId(userId, trainerDto);
        });
    }

    @Test
    void testDeleteTrainer_Success() {
        Long trainerId = 1L;
        when(trainerRepository.existsById(trainerId)).thenReturn(true);

        trainerService.deleteTrainer(trainerId);

        verify(trainerRepository).deleteById(trainerId);
    }

    @Test
    void testDeleteTrainer_NotFound() {
        Long trainerId = 1L;
        when(trainerRepository.existsById(trainerId)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            trainerService.deleteTrainer(trainerId);
        });
    }

    @Test
    void testGetTrainerById_Success() {
        Long trainerId = 1L;
        Trainer trainer = new Trainer();
        trainer.setId(trainerId);

        when(trainerRepository.findById(trainerId)).thenReturn(Optional.of(trainer));

        Trainer result = trainerService.getTrainerById(trainerId);

        assertEquals(trainerId, result.getId());
    }

    @Test
    void testGetTrainerById_NotFound() {
        Long trainerId = 1L;
        when(trainerRepository.findById(trainerId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            trainerService.getTrainerById(trainerId);
        });
    }

    @Test
    void testGetAllTrainers() {
        List<Trainer> trainers = Arrays.asList(new Trainer(), new Trainer());
        when(trainerRepository.findAll()).thenReturn(trainers);

        List<Trainer> result = trainerService.getAllTrainers();

        assertEquals(2, result.size());
    }
}
