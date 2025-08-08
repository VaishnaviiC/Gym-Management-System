package com.Membership.service;
 
import java.time.LocalDate;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.Membership.entity.Membership;

import com.Membership.entity.GymPackage;
import com.Membership.entity.MemberShipStatus;
import com.Membership.exception.ResourceNotFoundException;
import com.Membership.repository.MembershipRepository;
import com.Membership.repository.GymPackageRepository;
 
@Service
public class MembershipServiceImpl implements MembershipService {
 
    @Autowired
    private MembershipRepository membershipRepo;
 
    @Autowired
    private GymPackageRepository packageRepo;
 
    @Override
    public List<Membership> getAllMemberships() {
        return membershipRepo.findAll();
    }
 
    @Override
    public Membership enrollUserInPackage(Long userId, Long packageId) {
        GymPackage gymPackage = packageRepo.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found with ID: " + packageId));
        
        List<Membership> existingMemberships = membershipRepo.findByUserId(userId);
        for (Membership m : existingMemberships) {
            if (m.getGymPackage().getPackageId().equals(packageId) && m.getEndDate().isAfter(LocalDate.now())) {
                throw new IllegalStateException("You are already enrolled in this package. You can re-enroll after it expires.");
            }
        }
 
        LocalDate startDate = LocalDate.now();
        LocalDate endDate = startDate.plusDays(gymPackage.getDurationInDays());
 
        Membership membership = Membership.builder()
                .userId(userId)
                .gymPackage(gymPackage)
                .startDate(startDate)
                .endDate(endDate)
                .status(MemberShipStatus.ACTIVE)
                .build(); // status will be handled internally
 
        return membershipRepo.save(membership);
    }
 
    @Override
    public List<Membership> getMembershipsByUserId(Long userId) {
        return membershipRepo.findByUserId(userId);
    }
 
    @Override
    public void deleteMembership(Long membershipId) {
        Membership membership = membershipRepo.findById(membershipId)
                .orElseThrow(() -> new ResourceNotFoundException("Membership not found with ID: " + membershipId));
        membershipRepo.delete(membership);
    }
}