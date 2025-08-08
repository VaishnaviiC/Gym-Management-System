package com.Membership.service;

import java.util.List;

import com.Membership.entity.Membership;

public interface MembershipService {
	List<Membership> getAllMemberships();
    Membership enrollUserInPackage(Long userId, Long packageId);
    List<Membership> getMembershipsByUserId(Long userId);
    void deleteMembership(Long membershipId);

}