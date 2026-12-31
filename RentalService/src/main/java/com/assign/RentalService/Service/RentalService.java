package com.assign.RentalService.Service;

import java.time.LocalDateTime;
import java.util.List;

import com.assign.RentalService.Entity.Rental;

public interface RentalService {

	Rental createRental(Rental rental);

	Rental getRentalById(Long rentalId);

	List<Rental> getAllRentals();

	List<Rental> getRentalsByUserId(Long userId);

	List<Rental> getRentalsByBookingId(Long bookingId);

	List<Rental> getRentalsByVehicleId(Long vehicleId);

	Rental startRental(Long rentalId);

	Rental completeRental(Long rentalId, LocalDateTime actualReturnDateTime);

	Rental cancelRental(Long rentalId);
//
//	Rental calculateLateFee(Long rentalId);
	Rental startRental(Rental rental);

    Rental returnRental(Long rentalId);
}
