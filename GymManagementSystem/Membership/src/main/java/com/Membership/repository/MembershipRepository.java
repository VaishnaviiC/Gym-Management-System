package com.Membership.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Membership.entity.Membership;

import java.util.List;
import java.util.Optional;

public interface MembershipRepository extends JpaRepository<Membership, Long> {
    List<Membership> findByUserId(Long userId);

//	Optional<Membership> findByUserIdAndGymPackageIdAndStatus(Long userId, Long packageId, String status);
}