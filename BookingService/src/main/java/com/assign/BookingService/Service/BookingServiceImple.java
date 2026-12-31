package com.assign.BookingService.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.BookingService.BookingRepo;
import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

@Service
public class BookingServiceImple implements BookingService {

	@Autowired
	private BookingRepo bookingrepo;
	@Override
	public Booking createBooking(Booking booking) {
		
		// TODO Auto-generated method stub
		return bookingrepo.save(booking);
	}
	@Override
	public Optional<Booking> getBookingById(Integer id) {
		// TODO Auto-generated method stub
		return bookingrepo.findById(id);
	}
	@Override
	public List<Booking> getAllBookings() {
		// TODO Auto-generated method stub
		return bookingrepo.findAll();
	}
	@Override
	public List<Booking> getBookingsByUserId(Integer userId) {
		// TODO Auto-generated method stub
		return bookingrepo.findBookingByUserId(userId);
	}
	@Override
	public List<Booking> getBookingsByVehicleId(Integer vehicleId) {
		// TODO Auto-generated method stub
		return  bookingrepo.findBookingByVehicleId(vehicleId);
	}
	@Override
	public Booking cancelBooking(Integer bookingId) {
		// TODO Auto-generated method stub
		Booking booking = bookingrepo.findById(bookingId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found"));
		 bookingrepo.deleteById(bookingId);
		 return booking;
	}
	@Override
	public Booking updateBookingStatus(Integer bookingId, BookingStatus status) {
		Booking booking = bookingrepo.findById(bookingId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found"));
		booking.setBookingStatus(status);
		return bookingrepo.save(booking);
	}
	@Override
	public Booking calculateBookingAmount(Integer vehicleId, Booking booking) {
		
		return null;
	}
	@Override
	public boolean checkBookingAvailability(Long vehicleId, LocalDate startDate, LocalDate endDate) {

	    if (startDate == null || endDate == null || !endDate.isAfter(startDate)) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST,
	                "Invalid booking dates");
	    }

	    boolean exist = bookingrepo
	            .existsByVehicleIdAndBookingStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
	                    vehicleId,
	                    List.of(BookingStatus.PENDING, BookingStatus.CONFIRMED),
	                    endDate,
	                    startDate
	            );

	    return !exist;
	}

}
