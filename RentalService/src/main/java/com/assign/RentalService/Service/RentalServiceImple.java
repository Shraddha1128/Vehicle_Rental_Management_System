package com.assign.RentalService.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.RentalService.Client.BookingClient;
import com.assign.RentalService.DTO.BookingDTO;
import com.assign.RentalService.Entity.Rental;
import com.assign.RentalService.Entity.Rental.RentalStatus;
import com.assign.RentalService.Repository.RentalRepository;

@Service
public class RentalServiceImple implements RentalService {

	@Autowired
	private RentalRepository rentalrepo;
	
	@Override
	public Rental createRental(Rental rental) {
		// TODO Auto-generated method stub
		rentalrepo.save(rental);
		return rental;
	}

	@Override
	public Rental getRentalById(Long rentalId) {
		// TODO Auto-generated method stub
		return rentalrepo.findRentalByRentalId(rentalId);
	}

	@Override
	public List<Rental> getAllRentals() {
		// TODO Auto-generated method stub
		return rentalrepo.findAll();
	}

	@Override
	public List<Rental> getRentalsByUserId(Long userId) {
		// TODO Auto-generated method stub
		return rentalrepo.findRentalByUserId(userId);
	}

	@Override
	public List<Rental> getRentalsByBookingId(Long bookingId) {
		// TODO Auto-generated method stub
		return rentalrepo.findRentalByBookingId(bookingId);
	}

	@Override
	public List<Rental> getRentalsByVehicleId(Long vehicleId) {
		// TODO Auto-generated method stub
		 return rentalrepo.findRentalByVehicleId(vehicleId);
	}

	@Override
	public Rental startRental(Long rentalId) {
		Rental rental = rentalrepo.findRentalByRentalId(rentalId);
		if(rental == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rental Not Found");
		}
		if(rental.getRentalStatus() == RentalStatus.NOT_STARTED)
		{
			rental.setRentalStatus(RentalStatus.ONGOING);
		}
		rentalrepo.save(rental);
		return rental;
	}

	@Override
	public Rental completeRental(Long rentalId, LocalDateTime actualReturnDateTime) {
		Rental rental = rentalrepo.findRentalByRentalId(rentalId);
		if(rental == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rental Not Found");
		}
		if(rental.getRentalStatus() == RentalStatus.ONGOING || rental.getRentalStatus() == RentalStatus.OVERDUE)
		{
			rental.setRentalStatus(RentalStatus.COMPLETED);
			rental.setActualReturnDateTime(actualReturnDateTime);			
		}
		rentalrepo.save(rental);
		return rental;
	}

	@Override
	public Rental cancelRental(Long rentalId) {
		Rental rental = rentalrepo.findRentalByRentalId(rentalId);
		if(rental == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Rental Not Found");
		}
		if(rental.getRentalStatus() == RentalStatus.NOT_STARTED)
		{
			rental.setRentalStatus(RentalStatus.CANCELLED);
		}
		rentalrepo.save(rental);
		return rental;
	}

	@Autowired
	private BookingClient bookingclient;
	
	@Override
	public Rental startRental(Rental rental) {

	    BookingDTO booking = bookingclient.getBookingById(rental.getBookingId());

	    if (booking == null) {
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found");
	    }

	    String status = String.valueOf(booking.getBookingStatus()).trim();

	    if (!"CONFIRMED".equalsIgnoreCase(status)) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
	                "Booking is not confirmed. Current status: " + status);
	    }

	    rental.setUserId(booking.getUserId());
	    rental.setVehicleId(booking.getVehicleId());
	    rental.setRentalStatus(RentalStatus.ONGOING);

	    return rentalrepo.save(rental);
	}

	
	@Override
	public Rental returnRental(Long rentalId) {

	    Rental rental = rentalrepo.findRentalByRentalId(rentalId);

	    if (rental == null) {
	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "Rental Not Found");
	    }

	    rental.setRentalStatus(RentalStatus.COMPLETED);

	    Rental updatedRental = rentalrepo.save(rental);

	    bookingclient.updateBookingStatus(
	            rental.getBookingId(), "COMPLETED");

	    return updatedRental;
	}
	

}
