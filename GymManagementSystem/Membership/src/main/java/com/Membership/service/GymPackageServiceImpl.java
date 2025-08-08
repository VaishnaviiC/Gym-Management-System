package com.Membership.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Membership.entity.GymPackage;
import com.Membership.repository.GymPackageRepository;
import com.Membership.exception.ResourceNotFoundException;


@Service
public class GymPackageServiceImpl implements GymPackageService {

    @Autowired
    private GymPackageRepository gymPackageRepository;

    @Override
    public GymPackage createPackage(GymPackage gymPackage) {
        return gymPackageRepository.save(gymPackage);
    }

    @Override
    public List<GymPackage> getAllPackages() {
        return gymPackageRepository.findAll();
    }

    @Override
    public GymPackage getPackageById(Long packageId) {
        return gymPackageRepository.findById(packageId)
                .orElseThrow(() -> new ResourceNotFoundException("Package not found with ID: " + packageId));
    }

    @Override
    public GymPackage updatePackage(Long packageId, GymPackage updatedPackage) {
        GymPackage existingPackage = getPackageById(packageId);
        existingPackage.setName(updatedPackage.getName());
        existingPackage.setPrice(updatedPackage.getPrice());
        existingPackage.setDurationInDays(updatedPackage.getDurationInDays());
        return gymPackageRepository.save(existingPackage);
    }

    @Override
    public void deletePackage(Long packageId) {
        GymPackage existingPackage = getPackageById(packageId);
        gymPackageRepository.delete(existingPackage);
    }
}
