package com.serviceTestcases;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import com.Entity.Role;
import com.Entity.User;
import com.Exception.UserException;
import com.Repository.AdminRepo;
import com.Service.AdminService;



@ExtendWith(MockitoExtension.class)
public class AdminServiceTestCases {

    @Mock
    private AdminRepo adminRepo;

    @InjectMocks
    private AdminService adminService;

    private User trainer1;
    private User trainer2;

    @BeforeEach
    public void setup() {
        trainer1 = new User();
        trainer1.setUserId(1L);
        trainer1.setRole(Role.TRAINER);

        trainer2 = new User();
        trainer2.setUserId(2L);
        trainer2.setRole(Role.TRAINER);
    }

    @Test
    public void testGetAllTrainers() {
        List<User> trainers = Arrays.asList(trainer1, trainer2);
        when(adminRepo.findByRole(Role.TRAINER)).thenReturn(trainers);

        List<User> result = adminService.getAllTrainers();

        assertEquals(2, result.size());
        verify(adminRepo, times(1)).findByRole(Role.TRAINER);
    }

//    @Test
//    public void testGetAllUsers() {
//        Pageable pageable = PageRequest.of(0, 5);
//        List<User> users = Arrays.asList(trainer1, trainer2);
//        Page<User> userPage = new PageImpl<>(users);
//
//        when(adminRepo.findAll(pageable)).thenReturn(userPage);
//
//        Page<User> result = adminService.getAllUsers(pageable);
//
//        assertEquals(2, result.getContent().size());
//        verify(adminRepo, times(1)).findAll(pageable);
//    }

    @Test
    public void testDeleteById_Success() throws UserException {
        when(adminRepo.findById(1L)).thenReturn(Optional.of(trainer1));

        User result = adminService.deletebyId(1L);

        assertEquals(1L, result.getUserId());
        verify(adminRepo, times(1)).deleteById(1L);
    }

    @Test
    public void testDeleteById_Failure() {
        when(adminRepo.findById(99L)).thenReturn(Optional.empty());

        UserException exception = assertThrows(UserException.class, () -> {
            adminService.deletebyId(99L);
        });

        assertEquals("UserId is not Found", exception.getMessage());
        verify(adminRepo, never()).deleteById(anyLong());
    }
}

