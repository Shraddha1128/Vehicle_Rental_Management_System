package com.assign.VehicleService.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import com.assign.VehicleService.Entity.Vehicle;
import com.assign.VehicleService.Entity.Vehicle.FuelType;
import com.assign.VehicleService.Entity.Vehicle.TransmissionType;
import com.assign.VehicleService.Entity.Vehicle.VehicleCategory;
import com.assign.VehicleService.Entity.Vehicle.VehicleStatus;

public interface VehicleService {
    // CRUD Operations
    Vehicle addVehicle(Vehicle vehicle);

    List<Vehicle> getAllVehicles();

	

    Vehicle getVehicleById(Integer vehicleId);

    Vehicle updateVehicle(Integer vehicleId, Vehicle vehicle);

    void deleteVehicle(Integer vehicleId);

    List<Vehicle> getVehiclesByBrand(String brand);

    List<Vehicle> getVehiclesByCategory(VehicleCategory category);

    List<Vehicle> getVehiclesByFuelType(FuelType fuelType);

    List<Vehicle> getVehiclesByTransmissionType(TransmissionType transmissionType);

    List<Vehicle> getVehiclesByRentRange(BigDecimal minRent, BigDecimal maxRent);

    List<Vehicle> getVehiclesBySeatingCapacity(Integer seatingCapacity);

//    List<Vehicle> searchVehicles(
//            String brand,
//            VehicleCategory category,
//            FuelType fuelType,
//            TransmissionType transmissionType,
//            BigDecimal minRent,
//            BigDecimal maxRent,
//            Integer seatingCapacity
//    );
//
//
    // Availability Operations
    List<Vehicle> getAvailableVehicles();

    List<Vehicle> getAvailableVehiclesByCategory(VehicleCategory category);

    void updateVehicleStatus(Integer vehicleId, VehicleStatus status);

    boolean checkVehicleAvailability(Integer vehicleId);


    // Additional Operations
    Vehicle getVehicleByRegistrationNumber(String registrationNumber);

    long getVehicleCount();

    long getVehicleCountByStatus(VehicleStatus status);
    
    Vehicle updateVehicleStatus(Long vehicleId, VehicleStatus status);

}