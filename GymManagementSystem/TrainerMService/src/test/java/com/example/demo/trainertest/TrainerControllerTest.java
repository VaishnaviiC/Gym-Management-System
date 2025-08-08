package com.example.demo.trainertest;

import com.example.demo.ControllerLayer.TrainerController;
import com.example.demo.Entitys.Trainer;
import com.example.demo.Entitys.TrainerDto;
import com.example.demo.ServiceLayer.TrainerService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TrainerControllerTest {

    @Mock
    private TrainerService trainerService;

    @InjectMocks
    private TrainerController trainerController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddTrainerByUserId() {
        TrainerDto dto = new TrainerDto();
        Trainer trainer = new Trainer();
        when(trainerService.addTrainerByUserId(1L, dto)).thenReturn(trainer);

        ResponseEntity<Trainer> response = trainerController.addTrainerByUserId(1L, dto);

        assertEquals(trainer, response.getBody());
        verify(trainerService).addTrainerByUserId(1L, dto);
    }

    @Test
    void testDeleteTrainer() {
        ResponseEntity<String> response = trainerController.deleteTrainer(1L);

        assertEquals("Deleted Successfully", response.getBody());
        verify(trainerService).deleteTrainer(1L);
    }

    @Test
    void testGetTrainer() {
        Trainer trainer = new Trainer();
        when(trainerService.getTrainerById(1L)).thenReturn(trainer);

        ResponseEntity<Trainer> response = trainerController.getTrainer(1L);

        assertEquals(trainer, response.getBody());
        verify(trainerService).getTrainerById(1L);
    }

    @Test
    void testGetAllTrainers() {
        List<Trainer> trainers = Arrays.asList(new Trainer(), new Trainer());
        when(trainerService.getAllTrainers()).thenReturn(trainers);

        ResponseEntity<List<Trainer>> response = trainerController.getAllTrainers();

        assertEquals(2, response.getBody().size());
        verify(trainerService).getAllTrainers();
    }

    @Test
    void testUserFallback() {
        TrainerDto dto = new TrainerDto();
        Throwable t = new RuntimeException("Service down");

        ResponseEntity<Trainer> response = trainerController.userfallback(1L, dto, t);

        assertEquals("Unavailable", response.getBody().getName());
        assertEquals("Service temporarily unavailable", response.getBody().getSpecialization());
    }
}
