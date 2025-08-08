package com.paymentservice.repository;

import java.util.List;
//import java.util.Optional;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.paymentservice.entity.PaymentDetails;


@Repository
public interface PaymentRepository extends JpaRepository<PaymentDetails, Long> {
    List<PaymentDetails> findByPackageId( Long packageId);

	Optional<PaymentDetails> findByUserIdAndPackageId(Long userId, Long packageId);
}
//Uses PaymentRepository to fetch PaymentDetails based on the packageId.