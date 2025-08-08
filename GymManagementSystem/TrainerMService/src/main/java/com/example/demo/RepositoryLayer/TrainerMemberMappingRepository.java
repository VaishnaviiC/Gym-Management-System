package com.example.demo.RepositoryLayer;





import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.Entitys.TrainerMemberMapping;

import java.util.List;

import org.springframework.stereotype.Repository;

@Repository
public interface TrainerMemberMappingRepository extends JpaRepository<TrainerMemberMapping, Long> {
    List<TrainerMemberMapping> findByTrainerId(Long trainerId);
    List<TrainerMemberMapping> findByMemberId(Long memberId);
}

