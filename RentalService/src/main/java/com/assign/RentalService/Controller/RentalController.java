package com.assign.RentalService.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assign.RentalService.Entity.Rental;
import com.assign.RentalService.Service.RentalService;

@RestController
@RequestMapping("/api/rentals")
public class RentalController {

	@Autowired
	private RentalService rentalservice;
	
	@GetMapping
	public List<Rental> getAllRentals() {
		return rentalservice.getAllRentals();
	}
	
	@PostMapping
	public Rental createRental(@RequestBody Rental rental) {
		return rentalservice.createRental(rental);
	}
	@GetMapping("/{rentalId}")
	public Rental getRentalById(@PathVariable Long rentalId) {
		return rentalservice.getRentalById(rentalId);
	}
	
	@GetMapping("/userId/{userId}")
	public List<Rental> getRentalsByUserId(@PathVariable Long userId) {
		// TODO Auto-generated method stub
		return rentalservice.getRentalsByUserId(userId);
	}

	@GetMapping("/bookingId/{bookingId}")
	public List<Rental> getRentalsByBookingId(@PathVariable Long bookingId) {
		// TODO Auto-generated method stub
		return rentalservice.getRentalsByBookingId(bookingId);
	}

	@GetMapping("/vehicleId/{vehicleId}")
	public List<Rental> getRentalsByVehicleId(@PathVariable Long vehicleId) {
		// TODO Auto-generated method stub
		 return rentalservice.getRentalsByVehicleId(vehicleId);
	}
	
	@PutMapping("/startRental/{rentalId}")
	public Rental startRental(@PathVariable Long rentalId) {
		return rentalservice.startRental(rentalId);
	}
	
	@PutMapping("/completeRental/{rentalId}")
	public Rental completeRental(
	        @PathVariable Long rentalId,
	        @RequestParam LocalDateTime actualReturnDateTime) {

	    return rentalservice.completeRental(rentalId, actualReturnDateTime);
	}
	
	@PutMapping("/cancelRental/{rentalId}")
	public Rental cancelRental(@PathVariable Long rentalId) {
		return rentalservice.cancelRental(rentalId);
	}
}
