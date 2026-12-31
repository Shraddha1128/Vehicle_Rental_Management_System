package com.assign.BookingService.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import com.assign.BookingService.BookingRepo;
import com.assign.BookingService.DTO.PaymentDTO;
import com.assign.BookingService.DTO.UserDTO;
import com.assign.BookingService.DTO.VehicleDTO;
import com.assign.BookingService.DTO.VehicleDTO.VehicleStatus;
import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;
import com.assign.BookingService.OpenFeignConfig.UserFeignClient;
import com.assign.BookingService.OpenFeignConfig.VehicleFeignClient;

@Service
public class BookingServiceImple implements BookingService {

	@Autowired
	private BookingRepo bookingrepo;
	
	@Autowired
	private UserFeignClient userFeignClient;
	@Override
	public Booking createBooking(Booking booking) {

	    UserDTO user = userFeignClient.getUserByUserId(booking.getUserId());

	    if (user == null) {
	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "User not found");
	    }

	    VehicleDTO vehicle = vehicleFeignClient
	            .getVehicleByVehicleId(booking.getVehicleId());

	    if (vehicle == null) {
	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "Vehicle not found");
	    }

	    boolean available = checkBookingAvailability(
	            booking.getVehicleId(),
	            booking.getStartDate(),
	            booking.getEndDate());

	    if (!available) {
	        throw new ResponseStatusException(
	                HttpStatus.CONFLICT, "Vehicle is not available");
	    }

	    long totalDays = ChronoUnit.DAYS.between(
	            booking.getStartDate(), booking.getEndDate());

	    booking.setTotalDays((int) totalDays);

	    BigDecimal totalAmount = vehicle.getRentPerDay()
	            .multiply(BigDecimal.valueOf(totalDays));

	    booking.setTotalAmount(totalAmount);

	    return bookingrepo.save(booking);
	}
	@Override
	public Booking getBookingById(Long bookingId) {

	    return bookingrepo.findById(bookingId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Booking not found"));
	}
	@Override
	public List<Booking> getAllBookings() {
		// TODO Auto-generated method stub
		return bookingrepo.findAll();
	}
	@Override
	public List<Booking> getBookingsByUserId(Long userId) {
		UserDTO user = userFeignClient.getUserByUserId(userId);
		if(user == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"User with this Booking not found");
		}	
		
		return bookingrepo.findBookingByUserId(userId);
	}
	@Override
	public List<Booking> getBookingsByVehicleId(Long vehicleId) {
		VehicleDTO vehicle = vehicleFeignClient.getVehicleByVehicleId(vehicleId);
		if(vehicle == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle with this Booking not found");
		}
		return  bookingrepo.findBookingByVehicleId(vehicleId);
	}
	@Override
	public Booking cancelBooking(Long bookingId) {

	    Booking booking = bookingrepo.findById(bookingId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Booking not found"));

	    booking.setBookingStatus(BookingStatus.CANCELLED);

	    return bookingrepo.save(booking);
	}
	@Override
	public Booking updateBookingStatus(Long bookingId, BookingStatus status) {

	    Booking booking = bookingrepo.findById(bookingId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Booking not found"));

	    if (status == null) {
	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST, "Booking status cannot be null");
	    }
	    
	    VehicleStatus vehcilestatus = null;
	    switch(status)
	    {
	    case COMPLETED :
	    {
	    	vehcilestatus = VehicleStatus.AVAILABLE;
	    	break;
	    }
	    case CONFIRMED :
	    {
	    	vehcilestatus = VehicleStatus.BOOKED;
	    	break;
	    }
	    case CANCELLED:
        case REJECTED:
        
        	vehcilestatus = VehicleStatus.AVAILABLE;
            break;

        default:
            break;
	    }
	    if(vehcilestatus != null)
	    {
	    	vehicleFeignClient.updateVehicleStatus(
	                booking.getVehicleId(), vehcilestatus);
	    }
	    booking.setBookingStatus(status);

	    return bookingrepo.save(booking);
	}
	@Override
	public Booking updateBooking(Long bookingId, Booking updatedBooking) {

	    Booking existingBooking = bookingrepo.findById(bookingId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Booking not found"));

	    if (updatedBooking.getStartDate() == null ||
	        updatedBooking.getEndDate() == null ||
	        !updatedBooking.getEndDate().isAfter(updatedBooking.getStartDate())) {

	        throw new ResponseStatusException(
	                HttpStatus.BAD_REQUEST, "Invalid booking dates");
	    }

	    UserDTO user = userFeignClient.getUserByUserId(updatedBooking.getUserId());

	    if (user == null) {
	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "User not found");
	    }

	    VehicleDTO vehicle = vehicleFeignClient
	            .getVehicleByVehicleId(updatedBooking.getVehicleId());

	    if (vehicle == null) {
	        throw new ResponseStatusException(
	                HttpStatus.NOT_FOUND, "Vehicle not found");
	    }

	    boolean exist = bookingrepo
	            .existsByVehicleIdAndBookingIdNotAndBookingStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
	                    updatedBooking.getVehicleId(),
	                    bookingId,
	                    List.of(BookingStatus.PENDING, BookingStatus.CONFIRMED),
	                    updatedBooking.getEndDate(),
	                    updatedBooking.getStartDate()
	            );

	    if (exist) {
	        throw new ResponseStatusException(
	                HttpStatus.CONFLICT, "Vehicle is not available");
	    }

	    long totalDays = ChronoUnit.DAYS.between(
	            updatedBooking.getStartDate(),
	            updatedBooking.getEndDate());

	    existingBooking.setUserId(updatedBooking.getUserId());
	    existingBooking.setVehicleId(updatedBooking.getVehicleId());
	    existingBooking.setStartDate(updatedBooking.getStartDate());
	    existingBooking.setEndDate(updatedBooking.getEndDate());
	    existingBooking.setPickupLocation(updatedBooking.getPickupLocation());
	    existingBooking.setDropLocation(updatedBooking.getDropLocation());
	    existingBooking.setTotalDays((int) totalDays);

	    BigDecimal totalAmount = vehicle.getRentPerDay()
	            .multiply(BigDecimal.valueOf(totalDays));

	    existingBooking.setTotalAmount(totalAmount);

	    existingBooking.setBookingStatus(updatedBooking.getBookingStatus());

	    return bookingrepo.save(existingBooking);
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
	@Override
	public UserDTO getUserByBookingId(Long bookingId) {
		
		Booking booking = bookingrepo.findBookingByBookingId(bookingId);
		if(booking == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found");
		}
		UserDTO user = userFeignClient.getUserByUserId(booking.getUserId());
		if(user == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"User with this Booking not found");
		}	
		
		return user;
	}
	
	@Autowired
	private VehicleFeignClient vehicleFeignClient;
	
	@Override
	public VehicleDTO getVehicleByBookingId(Long bookingId) {
		Booking booking = bookingrepo.findBookingByBookingId(bookingId);
		if(booking == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Booking not found");
		}
		VehicleDTO vehicle = vehicleFeignClient
		        .getVehicleByVehicleId(booking.getVehicleId());
		if(vehicle == null)
		{
			throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle with this Booking not found");
		}	
		return vehicle;
	}
	
	@Autowired
	private RestClient restClient;
	
	@Override
	public PaymentDTO makePayment(PaymentDTO payment) {

	    return restClient.post()
	            .uri("/api/payments")
	            .body(payment)
	            .retrieve()
	            .body(PaymentDTO.class);
	}

	
	@Override
	public PaymentDTO processPayment(Long paymentId) {

	    return restClient.put()
	            .uri("/api/payments/processpayment/{paymentId}", paymentId)
	            .retrieve()
	            .body(PaymentDTO.class);
	}
	
	

}
