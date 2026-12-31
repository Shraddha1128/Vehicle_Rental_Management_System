package com.assign.BookingService.Service;

import java.util.List;
import java.util.Optional;

import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

public interface BookingService {



    // Create a new booking
    Booking createBooking(Booking booking);

    // Get booking by ID
    Optional<Booking> getBookingById(Integer id);

    // Get all bookings
    List<Booking> getAllBookings();

    // Get bookings by customer ID
    List<Booking> getBookingsByUserId(Integer userId);

    // Get bookings by vehicle ID
    List<Booking> getBookingsByVehicleId(Integer vehicleId);

    // Cancel booking
    Booking cancelBooking(Integer bookingId);

    // Update booking status
    Booking updateBookingStatus(Integer bookingId, BookingStatus status);

    // Calculate booking amount
    Booking calculateBookingAmount(Integer vehicleId, Booking booking);

    // Check vehicle availability for selected dates
    boolean checkBookingAvailability(Long vehicleId, 
                                     java.time.LocalDate startDate,
                                     java.time.LocalDate endDate);

}