package com.assign.RentalService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.RentalService.Entity.Rental;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Integer> {

	Rental findRentalByRentalId(Long rentalId);

	List<Rental> findRentalByUserId(Long userId);

	List<Rental> findRentalByBookingId(Long bookingId);

	List<Rental> findRentalByVehicleId(Long vehicleId);

}
