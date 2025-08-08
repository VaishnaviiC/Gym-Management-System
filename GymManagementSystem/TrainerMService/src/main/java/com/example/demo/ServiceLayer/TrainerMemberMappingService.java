package com.example.demo.ServiceLayer;

import com.example.demo.Entitys.TrainerMemberMapping;
import com.example.demo.Entitys.UserDto;
import com.example.demo.FeignClientLayer.UserClient;
import com.example.demo.RepositoryLayer.TrainerMemberMappingRepository;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j
@Service
public class TrainerMemberMappingService {

    @Autowired
    private TrainerMemberMappingRepository mappingRepository;

    @Autowired
    private UserClient userClient;

    public TrainerMemberMapping assignTrainerToMember(Long trainerId, Long memberId) {
        log.info("Assigning member ID {} to trainer ID {}", memberId, trainerId);

        boolean exists = mappingRepository.findByTrainerId(trainerId).stream()
            .anyMatch(m -> m.getMemberId().equals(memberId));
        if (exists) {
            log.warn("Member ID {} is already assigned to trainer ID {}", memberId, trainerId);
            throw new IllegalArgumentException("Member already assigned to this trainer.");
        }

        TrainerMemberMapping mapping = new TrainerMemberMapping();
        mapping.setTrainerId(trainerId);
        mapping.setMemberId(memberId);
        TrainerMemberMapping savedMapping = mappingRepository.save(mapping);

        log.info("Successfully assigned member ID {} to trainer ID {}", memberId, trainerId);
        return savedMapping;
    }

    public List<UserDto> getMemberDetailsByTrainerId(Long trainerId) {
        log.info("Fetching member details for trainer ID {}", trainerId);

        List<Long> memberIds = mappingRepository.findByTrainerId(trainerId)
                .stream()
                .map(TrainerMemberMapping::getMemberId)
                .collect(Collectors.toList());

        log.debug("Found member IDs: {}", memberIds);

        List<UserDto> members = memberIds.stream()
                .map(userClient::getByUserId)
                .collect(Collectors.toList());

        log.info("Fetched {} member details for trainer ID {}", members.size(), trainerId);
        return members;
    }
}
