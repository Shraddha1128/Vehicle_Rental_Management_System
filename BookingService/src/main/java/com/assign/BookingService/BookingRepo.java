package com.assign.BookingService;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.BookingService.Entity.Booking;
import com.assign.BookingService.Entity.Booking.BookingStatus;

@Repository
public interface BookingRepo extends JpaRepository<Booking, Long> {

	List<Booking> findBookingByUserId(Long userId);

	List<Booking> findBookingByVehicleId(Long vehicleId);

	boolean existsByVehicleIdAndBookingStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
	        Long vehicleId,
	        List<BookingStatus> statuses,
	        LocalDate endDate,
	        LocalDate startDate
	);

	

	Booking findBookingByBookingId(Long bookingId);

	boolean existsByVehicleIdAndBookingIdNotAndBookingStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
			Long vehicleId, Long bookingId, List<BookingStatus> of, LocalDate endDate, LocalDate startDate);

}
