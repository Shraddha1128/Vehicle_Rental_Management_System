package com.assign.BookingService;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Integer> {

	List<Booking> findBookingByUserId(Integer userId);

	List<Booking> findBookingByVehicleId(Integer vehicleId);

	boolean existsByVehicleIdAndBookingStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
	        Long vehicleId,
	        List<BookingStatus> statuses,
	        LocalDate endDate,
	        LocalDate startDate
	);

}
