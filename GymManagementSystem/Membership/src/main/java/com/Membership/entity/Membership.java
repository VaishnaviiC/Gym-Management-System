package com.Membership.entity;
 
import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
 
 
import java.time.LocalDate;
 
@Entity
@Table(name = "memberships")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Membership {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long membershipId;
 
    @NotNull(message = "User ID is required")
    private Long userId;
 
    @ManyToOne
    @JoinColumn(name = "package_id")
    private GymPackage gymPackage;
    @NotNull(message = "Start date is required")
    @PastOrPresent(message = "Start date cannot be in the future")
    private LocalDate startDate;

 
    @NotNull(message = "End date is required")
    @FutureOrPresent(message = "End date cannot be in the past")
    private LocalDate endDate;
    
    @Column(nullable = false)
    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    private MemberShipStatus status;

 
 
    @Transient
    public MemberShipStatus getStatus() {
        LocalDate today = LocalDate.now();
        if ((startDate != null && endDate != null) && (today.isEqual(startDate) || (today.isAfter(startDate) && today.isBefore(endDate)))) {
            return MemberShipStatus.ACTIVE;
        } else {
            return MemberShipStatus.EXPIRED;
        } 
}
}