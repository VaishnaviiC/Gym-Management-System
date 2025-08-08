package com.paymentservice.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Membership.entity.Membership;
import com.paymentservice.model.GymPackage;



@FeignClient(name = "MEMBERSHIP")
public interface MembershipFeignClient {

//    @GetMapping("/packages/admin/{id}")
//    GymPackage getPackageById(@PathVariable("id") Long id);
    
    @PostMapping("/memberships/member-admin/enroll")
    Membership enrollUser(@RequestParam Long userId, @RequestParam Long packageId);
    
//    @PostMapping("/memberships/member-admin/enroll")
//    Membership enrollUserInPackage(@RequestParam Long userId,@RequestParam Long packageId);
    
}
