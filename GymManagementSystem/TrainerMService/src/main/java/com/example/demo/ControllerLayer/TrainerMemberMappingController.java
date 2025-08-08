package com.example.demo.ControllerLayer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.Entitys.TrainerMemberMapping;
import com.example.demo.Entitys.UserDto;
import com.example.demo.ServiceLayer.TrainerMemberMappingService;

import java.util.List;

@RestController
@RequestMapping("/trainer-mapping")
@CrossOrigin("http://localhost:4200")
public class TrainerMemberMappingController {

    @Autowired
    private TrainerMemberMappingService mappingService;

    @PostMapping("/assign")//Access for Member & admin
    public ResponseEntity<TrainerMemberMapping> assignTrainer(
            @RequestParam Long trainerId,
            @RequestParam Long memberId) {
        return ResponseEntity.ok(mappingService.assignTrainerToMember(trainerId, memberId));
    }

    @GetMapping("/{trainerId}/member-details")//access for Admin & Trainer
    public ResponseEntity<List<UserDto>> getMemberDetails(@PathVariable Long trainerId) {
        return ResponseEntity.ok(mappingService.getMemberDetailsByTrainerId(trainerId));
    }
}
