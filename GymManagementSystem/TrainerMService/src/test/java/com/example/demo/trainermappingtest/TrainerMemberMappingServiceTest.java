package com.example.demo.trainermappingtest;



import com.example.demo.Entitys.TrainerMemberMapping;
import com.example.demo.Entitys.UserDto;
import com.example.demo.FeignClientLayer.UserClient;
import com.example.demo.RepositoryLayer.TrainerMemberMappingRepository;
import com.example.demo.ServiceLayer.TrainerMemberMappingService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class TrainerMemberMappingServiceTest {

    @Mock
    private TrainerMemberMappingRepository mappingRepository;

    @Mock
    private UserClient userClient;

    @InjectMocks
    private TrainerMemberMappingService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAssignTrainerToMember_Success() {
        Long trainerId = 1L;
        Long memberId = 2L;

        when(mappingRepository.findByTrainerId(trainerId)).thenReturn(Collections.emptyList());

        TrainerMemberMapping savedMapping = new TrainerMemberMapping();
        savedMapping.setTrainerId(trainerId);
        savedMapping.setMemberId(memberId);

        when(mappingRepository.save(any(TrainerMemberMapping.class))).thenReturn(savedMapping);

        TrainerMemberMapping result = service.assignTrainerToMember(trainerId, memberId);

        assertNotNull(result);
        assertEquals(trainerId, result.getTrainerId());
        assertEquals(memberId, result.getMemberId());
        verify(mappingRepository).save(any(TrainerMemberMapping.class));
    }

    @Test
    void testAssignTrainerToMember_AlreadyAssigned() {
        Long trainerId = 1L;
        Long memberId = 2L;

        TrainerMemberMapping existing = new TrainerMemberMapping();
        existing.setTrainerId(trainerId);
        existing.setMemberId(memberId);

        when(mappingRepository.findByTrainerId(trainerId)).thenReturn(List.of(existing));

        assertThrows(IllegalArgumentException.class, () -> {
            service.assignTrainerToMember(trainerId, memberId);
        });
    }

    @Test
    void testGetMemberDetailsByTrainerId() {
        Long trainerId = 1L;

        TrainerMemberMapping mapping1 = new TrainerMemberMapping();
        mapping1.setMemberId(101L);

        TrainerMemberMapping mapping2 = new TrainerMemberMapping();
        mapping2.setMemberId(102L);

        when(mappingRepository.findByTrainerId(trainerId)).thenReturn(List.of(mapping1, mapping2));

        UserDto user1 = new UserDto();
        user1.setUserId(101L);
        user1.setUsername("Alice");

        UserDto user2 = new UserDto();
        user2.setUserId(102L);
        user2.setUsername("Bob");

        when(userClient.getByUserId(101L)).thenReturn(user1);
        when(userClient.getByUserId(102L)).thenReturn(user2);

        List<UserDto> result = service.getMemberDetailsByTrainerId(trainerId);

        assertEquals(2, result.size());
        assertEquals("Alice", result.get(0).getUsername());
        assertEquals("Bob", result.get(1).getUsername());
    }
}

