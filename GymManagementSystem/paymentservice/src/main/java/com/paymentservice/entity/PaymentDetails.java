package com.paymentservice.entity;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class PaymentDetails {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private Long userId;
	    private Long packageId;  // ADD THIS FIELD
	    private double amount;
	    private String paymentMode;
	    private LocalDate paymentDate;

	    @Enumerated(EnumType.STRING)
	    private PaymentStatus status;

	    private String paymentId;
	    private String paymentUrl;
			
		} 

