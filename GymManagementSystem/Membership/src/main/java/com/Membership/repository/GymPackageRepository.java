package com.Membership.repository;

import com.Membership.entity.GymPackage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GymPackageRepository extends JpaRepository<GymPackage, Long> {
	
}