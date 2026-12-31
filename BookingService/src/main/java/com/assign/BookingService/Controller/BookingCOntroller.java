package com.assign.BookingService.Controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assign.BookingService.DTO.PaymentDTO;
import com.assign.BookingService.DTO.UserDTO;
import com.assign.BookingService.DTO.VehicleDTO;
import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;
import com.assign.BookingService.Service.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingCOntroller {

	@Autowired
	private BookingService bookingservice;
	
	@PostMapping
	public String createBooking(@RequestBody Booking booking)
	{
		bookingservice.createBooking(booking);
		return "Booking Successfully";
	}
	
	@GetMapping
	public List<Booking> getAllBookings()
	{
		return bookingservice.getAllBookings();
	}
	
	@GetMapping("/{id}")
	public Booking getBookingsById(@PathVariable Long id)
	{
		return bookingservice.getBookingById(id);
	}
	
	@GetMapping("/userid/{userId}")
	public List<Booking> getBookingsByUserId(@PathVariable Long userId) {
		
		return bookingservice.getBookingsByUserId(userId);
	}
	
	@GetMapping("vehicleId/{vehicleId}")
	public List<Booking> getBookingsByVehicleId(@PathVariable Long vehicleId)
	{
		return bookingservice.getBookingsByVehicleId(vehicleId);
	}
	
	@DeleteMapping("/{bookingId}")
	public Booking cancelBooking(@PathVariable Long bookingId) {
	
		return bookingservice.cancelBooking(bookingId);
	}
	
	@PutMapping("/updatestatus/{bookingId}/status")
	public Booking updateBookingStatus(
	        @PathVariable Long bookingId,
	        @RequestParam BookingStatus status) {

	    return bookingservice.updateBookingStatus(bookingId, status);
	}
	
	@GetMapping("/check-availability")
	public boolean checkBookingAvailability(
	        @RequestParam Long vehicleId,
	        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
	        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {

	    return bookingservice.checkBookingAvailability(
	            vehicleId, startDate, endDate);
	}
	
	@GetMapping("/userbooking/{bookingId}")
	public UserDTO getUserByBookingId(@PathVariable Long bookingId)
	{
		return bookingservice.getUserByBookingId(bookingId);
	}
	
	@GetMapping("/vehiclebooking/{bookingId}")
	public VehicleDTO getVehicleByBookingId(@PathVariable Long bookingId) {
		return bookingservice.getVehicleByBookingId(bookingId);
	}
	
	@PutMapping("/updatebooking/{vehicleId}")
	public Booking calculateBookingAmount(@PathVariable Long vehicleId,@RequestBody Booking booking)
	{
		return bookingservice.updateBooking(vehicleId, booking);
	}
	
	@PostMapping("/makepayment")
	public PaymentDTO makePayment(@RequestBody PaymentDTO payment) {
	    return bookingservice.makePayment(payment);
	}
	
	@PutMapping("/processpayment/{paymentId}")
	public PaymentDTO processPayment(@PathVariable Long paymentId) {
		return bookingservice.processPayment(paymentId);
	}
}
