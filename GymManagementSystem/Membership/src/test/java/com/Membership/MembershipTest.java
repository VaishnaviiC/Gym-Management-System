//package com.Membership;
//
//import org.junit.jupiter.api.Test;
//
//import com.Membership.entity.GymPackage;
//import com.Membership.entity.Membership;
//
//import java.time.LocalDate;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class MembershipTest {
//
//    @Test
//    void testMembershipBuilderAndFields() {
//        GymPackage gymPackage = GymPackage.builder()
//                .packageId(1L)
//                .name("Basic")
//                .price(499.99)
//                .durationInDays(30)
//                .build();
//
//        LocalDate startDate = LocalDate.now();
//        LocalDate endDate = startDate.plusDays(30);
//
//        Membership membership = Membership.builder()
//                .membershipId(1L)
//                .userId(1001L)
//                .gymPackage(gymPackage)
//                .startDate(startDate)
//                .endDate(endDate)
//                .status("Active")
//                .build();
//
//        assertEquals(1L, membership.getMembershipId());
//        assertEquals(1001L, membership.getUserId());
//        assertEquals(gymPackage, membership.getGymPackage());
//        assertEquals(startDate, membership.getStartDate());
//        assertEquals(endDate, membership.getEndDate());
//        assertEquals("Active", membership.getStatus());
//    }
//
//    @Test
//    void testNoArgsConstructor() {
//        Membership membership = new Membership();
//        assertNotNull(membership);
//    }
//
//    @Test
//    void testAllArgsConstructor() {
//        GymPackage gymPackage = new GymPackage(3L, "Annual", 2999.99, 365);
//        LocalDate startDate = LocalDate.of(2025, 1, 1);
//        LocalDate endDate = LocalDate.of(2026, 1, 1);
//
//        Membership membership = new Membership(2L, 2002L, gymPackage, startDate, endDate, "Expired");
//
//        assertEquals(2L, membership.getMembershipId());
//        assertEquals(2002L, membership.getUserId());
//        assertEquals("Expired", membership.getStatus());
//        assertEquals(gymPackage, membership.getGymPackage());
//    }
//}
