package com.assign.RentalService.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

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

    // Get rental by ID
    @GetMapping("/{rentalId:\\d+}")
    public Rental getRentalById(@PathVariable Long rentalId) {
        return rentalservice.getRentalById(rentalId);
    }

    @GetMapping("/userId/{userId}")
    public List<Rental> getRentalsByUserId(@PathVariable Long userId) {
        return rentalservice.getRentalsByUserId(userId);
    }

    @GetMapping("/bookingId/{bookingId}")
    public List<Rental> getRentalsByBookingId(@PathVariable Long bookingId) {
        return rentalservice.getRentalsByBookingId(bookingId);
    }

    @GetMapping("/vehicleId/{vehicleId}")
    public List<Rental> getRentalsByVehicleId(@PathVariable Long vehicleId) {
        return rentalservice.getRentalsByVehicleId(vehicleId);
    }

    // Start an already-created rental
    @PutMapping("/startRental/{rentalId}")
    public Rental startRental(@PathVariable Long rentalId) {
        return rentalservice.startRental(rentalId);
    }

    // Complete an existing rental
    @PutMapping("/completeRental/{rentalId}")
    public Rental completeRental(
            @PathVariable Long rentalId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime actualReturnDateTime) {

        return rentalservice.completeRental(rentalId, actualReturnDateTime);
    }

    @PutMapping("/cancelRental/{rentalId}")
    public Rental cancelRental(@PathVariable Long rentalId) {
        return rentalservice.cancelRental(rentalId);
    }

    // Create rental after checking booking in Booking Service
    @PostMapping("/start")
    public Rental startRentalFromBooking(@RequestBody Rental rental) {
        return rentalservice.startRental(rental);
    }

    // Return rental and update Booking Service
    @PutMapping("/return/{rentalId}")
    public Rental returnRental(@PathVariable Long rentalId) {
        return rentalservice.returnRental(rentalId);
    }
}