package com.assign.BookingService.Entity;



import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingId;

    private Long userId;

    private Long vehicleId;

    private LocalDateTime bookingDate;

    private LocalDate startDate;

    private LocalDate endDate;

    private String pickupLocation;

    private String dropLocation;

    private Integer totalDays;

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private BookingStatus bookingStatus;

    @CreationTimestamp
    private LocalDateTime createdAt;
    
    public enum BookingStatus {

        PENDING,
        CONFIRMED,
        CANCELLED,
        COMPLETED,
        REJECTED
    }
}
