//package com.Membership;
//
//
//import com.Membership.controller.MembershipController;
//import com.Membership.entity.GymPackage;
//import com.Membership.entity.Membership;
//import com.Membership.service.MembershipService;
//import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.time.LocalDate;
//import java.util.Arrays;
//
//import static org.mockito.Mockito.*;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(MembershipController.class)
//class MembershipControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private MembershipService membershipService;
//
//    @Test
//    void testGetAllMemberships() throws Exception {
//        when(membershipService.getAllMemberships()).thenReturn(Arrays.asList(
//                new Membership(1L, 101L, null, LocalDate.now(), LocalDate.now().plusDays(30), "Active")
//        ));
//
//        mockMvc.perform(get("/memberships/admin/all"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.size()").value(1));
//    }
//
//    @Test
//    void testEnrollUser() throws Exception {
//        GymPackage gymPackage = new GymPackage(1L, "Basic", 499.99, 30);
//        Membership membership = new Membership(1L, 101L, gymPackage, LocalDate.now(), LocalDate.now().plusDays(30), "Active");
//
//        when(membershipService.enrollUserInPackage(101L, 1L)).thenReturn(membership);
//
//        mockMvc.perform(post("/memberships/member-admin/enroll")
//                .param("userId", "101")
//                .param("packageId", "1"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.status").value("Active"));
//    }
//
//    @Test
//    void testGetUserMemberships() throws Exception {
//        when(membershipService.getMembershipsByUserId(101L)).thenReturn(Arrays.asList(
//                new Membership(1L, 101L, null, LocalDate.now(), LocalDate.now().plusDays(30), "Active")
//        ));
//
//        mockMvc.perform(get("/memberships/admin/user/101"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.size()").value(1));
//    }
//}
