package com.assign.RentalService.DTO;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.assign.RentalService.Entity.Rental;
import com.assign.RentalService.Entity.Rental.RentalStatus;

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
public class RentalResponseDTO {


	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	public Long rentalId;
	public Long bookingId;
	public Long userId;
	public Long vehicleId;
	
	public LocalDateTime pickupDateTime;
	
	public LocalDateTime expectedReturnDateTime;
	
	public LocalDateTime actualReturnDateTime;
	
	public String pickupLocation;
	
	public String returnLocation;
	
	public BigDecimal lateFee;
	
	@Enumerated(EnumType.STRING)
	public RentalStatus rentalStatus;
	
	@CreationTimestamp
	public LocalDateTime createdAt;
}
