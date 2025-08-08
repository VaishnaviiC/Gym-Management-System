package com.Membership.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Membership.service.MembershipService;
import com.Membership.entity.Membership;

@RestController
@RequestMapping("/memberships")
@CrossOrigin("http://localhost:4200")
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @GetMapping("/admin/all")
    public ResponseEntity<List<Membership>> getAllMemberships() {
        return ResponseEntity.ok(membershipService.getAllMemberships());
    }
    
    
    @PostMapping("/member-admin/enroll")
    public ResponseEntity<Membership> enrollUser(@RequestParam Long userId, @RequestParam Long packageId) {
        Membership membership = membershipService.enrollUserInPackage(userId, packageId);
        return ResponseEntity.ok(membership);
    }

    @GetMapping("/member-admin/user/{userId}")
    public ResponseEntity<List<Membership>> getUserMemberships(@PathVariable Long userId) {
        return ResponseEntity.ok(membershipService.getMembershipsByUserId(userId));
    }

    @DeleteMapping("admin/delete/{membershipId}")
    public ResponseEntity<String> deleteMembership(@PathVariable Long membershipId) {
        membershipService.deleteMembership(membershipId);
        return ResponseEntity.ok("Membership with ID " + membershipId + " deleted successfully.");
    }
}
