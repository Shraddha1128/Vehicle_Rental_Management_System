package com.assign.VehicleService.Repository;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.assign.VehicleService.Entity.Vehicle;
import com.assign.VehicleService.Entity.Vehicle.FuelType;
import com.assign.VehicleService.Entity.Vehicle.TransmissionType;
import com.assign.VehicleService.Entity.Vehicle.VehicleCategory;
import com.assign.VehicleService.Entity.Vehicle.VehicleStatus;

public interface VehicleRepository extends JpaRepository<Vehicle,Integer> {

	

	

	boolean existsByRegistrationNumber(String registrationNumber);

	List<Vehicle> findVehicleByBrand(String brand);

	List<Vehicle> findVehicleByCategory(VehicleCategory category);

	List<Vehicle> findVehicleByFuelType(FuelType fuelType);

	List<Vehicle> findVehicleByTransmissionType(TransmissionType transmissionType);

	

	List<Vehicle> findVehiclesByRentPerDayBetween(BigDecimal minRent, BigDecimal maxRent);

	List<Vehicle> findVehicleBySeatingCapacity(Integer seatingCapacity);

	Vehicle findVehicleByRegistrationNumber(String registrationNumber);

	long countByStatus(VehicleStatus status);

	Vehicle findVehicleByVehicleId(Long vehicleId);

}
