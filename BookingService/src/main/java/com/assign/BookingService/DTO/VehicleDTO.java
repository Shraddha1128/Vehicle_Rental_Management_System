package com.assign.BookingService.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class VehicleDTO {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long vehicleId;

	    @Column(nullable = false)
	    private String vehicleName;

	    @Column(nullable = false, unique = true)
	    private String registrationNumber;

	    @Column(nullable = false)
	    private String brand;

	    @Column(nullable = false)
	    private String model;

	    private Integer manufacturingYear;

	    @Enumerated(EnumType.STRING)
	    private FuelType fuelType;

	    @Enumerated(EnumType.STRING)
	    private TransmissionType transmissionType;

	    @Enumerated(EnumType.STRING)
	    private VehicleCategory category;

	    private Integer seatingCapacity;

	    @Column(nullable = false, precision = 10, scale = 2)
	    private BigDecimal rentPerDay;

	    private String imageUrl;

	    @Column(length = 1000)
	    private String description;

	    @Enumerated(EnumType.STRING)
	    private VehicleStatus status = VehicleStatus.AVAILABLE;

	    @CreationTimestamp
	    private LocalDateTime createdAt;

	    @UpdateTimestamp
	    private LocalDateTime updatedAt;
	    
	 // Fuel Type Enum
	    public enum FuelType {
	        PETROL,
	        DIESEL,
	        CNG,
	        ELECTRIC,
	        HYBRID
	    }

	    // Transmission Type Enum
	    public enum TransmissionType {
	        MANUAL,
	        AUTOMATIC,
	        AMT,
	        CVT,
	        DCT
	    }

	    // Vehicle Category Enum
	    public enum VehicleCategory {
	        HATCHBACK,
	        SEDAN,
	        SUV,
	        MUV,
	        LUXURY,
	        SPORTS,
	        BIKE,
	        SCOOTER
	    }

	    // Vehicle Status Enum
	    public enum VehicleStatus {
	        AVAILABLE,
	        BOOKED,
	        MAINTENANCE,
	        INACTIVE
	    }
}
