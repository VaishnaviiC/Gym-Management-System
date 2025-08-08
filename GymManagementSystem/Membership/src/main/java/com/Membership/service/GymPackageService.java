package com.Membership.service;

import java.util.List;

import com.Membership.entity.GymPackage;

public interface GymPackageService {
	GymPackage createPackage(GymPackage gymPackage);
    List<GymPackage> getAllPackages();
    GymPackage getPackageById(Long packageId);
    GymPackage updatePackage(Long packageId, GymPackage updatedPackage);
    void deletePackage(Long packageId);

}
