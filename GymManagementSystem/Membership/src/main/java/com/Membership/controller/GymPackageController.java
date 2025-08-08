package com.Membership.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Membership.service.GymPackageService;



import com.Membership.entity.GymPackage;

@RestController
@RequestMapping("/packages")
@CrossOrigin("http://localhost:4200")
public class GymPackageController {

    @Autowired
    private GymPackageService gymPackageService;

    @PostMapping("/admin/create")
    public ResponseEntity<GymPackage> createPackage(@RequestBody GymPackage gymPackage) {
        GymPackage createdPackage = gymPackageService.createPackage(gymPackage);
        return ResponseEntity.ok(createdPackage);
    }

    @GetMapping("/member-admin/all")//Member Access & admin Access
    public ResponseEntity<List<GymPackage>> getAllPackages() {
        List<GymPackage> packages = gymPackageService.getAllPackages();
        return ResponseEntity.ok(packages);
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<GymPackage> getPackage(@PathVariable Long id) {
        GymPackage gymPackage = gymPackageService.getPackageById(id);
        return ResponseEntity.ok(gymPackage);
    }

    @PutMapping("/admin/update/{id}")
    public ResponseEntity<GymPackage> updatePackage(@PathVariable Long id, @RequestBody GymPackage updatedPackage) {
        GymPackage gymPackage = gymPackageService.updatePackage(id, updatedPackage);
        return ResponseEntity.ok(gymPackage);
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<String> deletePackage(@PathVariable Long id) {
        gymPackageService.deletePackage(id);
        return ResponseEntity.ok("Package with ID " + id + " deleted successfully.");
    }
    
}
