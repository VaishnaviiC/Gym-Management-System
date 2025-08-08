package com.example.demo.trainermappingtest;



import com.example.demo.ControllerLayer.TrainerMemberMappingController;
import com.example.demo.Entitys.TrainerMemberMapping;
import com.example.demo.Entitys.UserDto;
import com.example.demo.ServiceLayer.TrainerMemberMappingService;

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

public class TrainerMemberMappingControllerTest {

    @Mock
    private TrainerMemberMappingService mappingService;

    @InjectMocks
    private TrainerMemberMappingController controller;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAssignTrainer() {
        Long trainerId = 1L;
        Long memberId = 2L;

        TrainerMemberMapping mapping = new TrainerMemberMapping();
        mapping.setTrainerId(trainerId);
        mapping.setMemberId(memberId);

        when(mappingService.assignTrainerToMember(trainerId, memberId)).thenReturn(mapping);

        ResponseEntity<TrainerMemberMapping> response = controller.assignTrainer(trainerId, memberId);

        assertNotNull(response.getBody());
        assertEquals(trainerId, response.getBody().getTrainerId());
        assertEquals(memberId, response.getBody().getMemberId());
        verify(mappingService).assignTrainerToMember(trainerId, memberId);
    }

    @Test
    void testGetMemberDetails() {
        Long trainerId = 1L;

        UserDto user1 = new UserDto();
        user1.setUserId(101L);
        user1.setUsername("Alice");

        UserDto user2 = new UserDto();
        user2.setUserId(102L);
        user2.setUsername("Bob");

        List<UserDto> users = Arrays.asList(user1, user2);

        when(mappingService.getMemberDetailsByTrainerId(trainerId)).thenReturn(users);

        ResponseEntity<List<UserDto>> response = controller.getMemberDetails(trainerId);

        assertEquals(2, response.getBody().size());
        assertEquals("Alice", response.getBody().get(0).getUsername());
        verify(mappingService).getMemberDetailsByTrainerId(trainerId);
    }
}

