//package com.Membership;
//
//import com.Membership.entity.GymPackage;
//import com.Membership.entity.Membership;
//import com.Membership.exception.ResourceNotFoundException;
//import com.Membership.repository.GymPackageRepository;
//import com.Membership.repository.MembershipRepository;
//import com.Membership.service.MembershipServiceImpl;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.MockitoAnnotations;
//
//import java.time.LocalDate;
//import java.util.Arrays;
//import java.util.Collections;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.Mockito.*;
//
//class MembershipServiceImplTest {
//
//    @Mock
//    private MembershipRepository membershipRepo;
//
//    @Mock
//    private GymPackageRepository packageRepo;
//
//    @InjectMocks
//    private MembershipServiceImpl membershipService;
//
//    @BeforeEach
//    void setUp() {
//        MockitoAnnotations.openMocks(this);
//    }
//
//    @Test
//    void testGetAllMemberships() {
//        when(membershipRepo.findAll()).thenReturn(Collections.emptyList());
//        assertNotNull(membershipService.getAllMemberships());
//    }
//
//    @Test
//    void testEnrollUserInPackage_Success() {
//        Long userId = 1L;
//        Long packageId = 2L;
//
//        GymPackage gymPackage = GymPackage.builder()
//                .packageId(packageId)
//                .durationInDays(30)
//                .build();
//
//        when(packageRepo.findById(packageId)).thenReturn(Optional.of(gymPackage));
//        when(membershipRepo.findByUserId(userId)).thenReturn(Collections.emptyList());
//
//        Membership savedMembership = Membership.builder()
//                .userId(userId)
//                .gymPackage(gymPackage)
//                .startDate(LocalDate.now())
//                .endDate(LocalDate.now().plusDays(30))
//                .status("ACTIVE")
//                .build();
//
//        when(membershipRepo.save(any(Membership.class))).thenReturn(savedMembership);
//
//        Membership result = membershipService.enrollUserInPackage(userId, packageId);
//
//        assertEquals(userId, result.getUserId());
//        assertEquals(gymPackage, result.getGymPackage());
//    }
//
//    @Test
//    void testEnrollUserInPackage_AlreadyEnrolled() {
//        Long userId = 1L;
//        Long packageId = 2L;
//
//        GymPackage gymPackage = GymPackage.builder()
//                .packageId(packageId)
//                .durationInDays(30)
//                .build();
//
//        Membership activeMembership = Membership.builder()
//                .userId(userId)
//                .gymPackage(gymPackage)
//                .startDate(LocalDate.now().minusDays(10))
//                .endDate(LocalDate.now().plusDays(10))
//                .build();
//
//        when(packageRepo.findById(packageId)).thenReturn(Optional.of(gymPackage));
//        when(membershipRepo.findByUserId(userId)).thenReturn(Arrays.asList(activeMembership));
//
//        assertThrows(IllegalStateException.class, () ->
//                membershipService.enrollUserInPackage(userId, packageId));
//    }
//
//    @Test
//    void testEnrollUserInPackage_PackageNotFound() {
//        when(packageRepo.findById(anyLong())).thenReturn(Optional.empty());
//
//        assertThrows(ResourceNotFoundException.class, () ->
//                membershipService.enrollUserInPackage(1L, 2L));
//    }
//
//    @Test
//    void testGetMembershipsByUserId() {
//        Long userId = 1L;
//        when(membershipRepo.findByUserId(userId)).thenReturn(Collections.emptyList());
//        assertNotNull(membershipService.getMembershipsByUserId(userId));
//    }
//}
