package com.assign.BookingService.DTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponseDTO {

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
    
    private UserDTO user;
    
    private VehicleDTO vehicle;
}
