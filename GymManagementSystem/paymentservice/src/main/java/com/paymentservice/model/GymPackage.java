package com.paymentservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GymPackage {

    private Long packageId;
    private String name;           // e.g., Basic, Premium, Annual
    private double price;
    private int durationInDays;    // e.g., 30, 90, 365
}
