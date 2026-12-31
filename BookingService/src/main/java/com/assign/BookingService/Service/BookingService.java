package com.assign.BookingService.Service;

import java.util.List;

import com.assign.BookingService.DTO.PaymentDTO;
import com.assign.BookingService.DTO.UserDTO;
import com.assign.BookingService.DTO.VehicleDTO;
import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

public interface BookingService {



    // Create a new booking
    Booking createBooking(Booking booking);

    // Get booking by ID
    Booking getBookingById(Long id);

    // Get all bookings
    List<Booking> getAllBookings();

    // Get bookings by customer ID
    List<Booking> getBookingsByUserId(Long userId);

    // Get bookings by vehicle ID
    List<Booking> getBookingsByVehicleId(Long vehicleId);

    // Cancel booking
    Booking cancelBooking(Long bookingId);

    // Update booking status
   
    // Calculate booking amount
    
    // Check vehicle availability for selected dates
    boolean checkBookingAvailability(Long vehicleId, 
                                     java.time.LocalDate startDate,
                                     java.time.LocalDate endDate);
    
    UserDTO getUserByBookingId(Long bookingId);
    
    VehicleDTO getVehicleByBookingId(Long bookingId);

	Booking updateBookingStatus(Long bookingId, BookingStatus status);

	Booking updateBooking(Long bookingId, Booking updatedBooking);
	
	PaymentDTO makePayment(PaymentDTO payment);

	public PaymentDTO processPayment(Long paymentId) ;
	
	

}