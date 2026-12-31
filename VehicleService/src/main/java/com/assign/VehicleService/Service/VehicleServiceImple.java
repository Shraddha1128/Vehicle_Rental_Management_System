package com.assign.VehicleService.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.VehicleService.Entity.Vehicle;
import com.assign.VehicleService.Entity.Vehicle.FuelType;
import com.assign.VehicleService.Entity.Vehicle.TransmissionType;
import com.assign.VehicleService.Entity.Vehicle.VehicleCategory;
import com.assign.VehicleService.Entity.Vehicle.VehicleStatus;
import com.assign.VehicleService.Repository.VehicleRepository;

@Service
public class VehicleServiceImple implements VehicleService {

	@Autowired
	private VehicleRepository vehiclerepo;
	
	@Override
	public Vehicle addVehicle(Vehicle vehicle) {

	    if (vehiclerepo.existsByRegistrationNumber(vehicle.getRegistrationNumber())) {

	        throw new ResponseStatusException(
	                HttpStatus.CONFLICT,
	                "Vehicle with this registration number already exists"
	        );
	    }

	    return vehiclerepo.save(vehicle);
	}
	@Override
	public List<Vehicle> getAllVehicles() {
		
		return vehiclerepo.findAll();
	}
	@Override
	public Vehicle getVehicleById(Integer vehicleId) {
		Vehicle vehicle = vehiclerepo.findById(vehicleId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle Not Found"));
		return vehicle;
	}
	@Override
	public void deleteVehicle(Integer vehicleId) {
		Vehicle vehicle = vehiclerepo.findById(vehicleId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle Not Found"));
		vehiclerepo.deleteById(vehicleId);
	}
	@Override
	public Vehicle updateVehicle(Integer vehicleId, Vehicle vehicle) {

	    Vehicle existingVehicle = vehiclerepo.findById(vehicleId)
	            .orElseThrow(() -> new ResponseStatusException(
	                    HttpStatus.NOT_FOUND, "Vehicle Not Found"));

	    if (vehicle.getVehicleName() != null)
	        existingVehicle.setVehicleName(vehicle.getVehicleName());

	    if (vehicle.getRegistrationNumber() != null) {
	        if (!existingVehicle.getRegistrationNumber().equals(vehicle.getRegistrationNumber())
	                && vehiclerepo.existsByRegistrationNumber(vehicle.getRegistrationNumber())) {

	            throw new ResponseStatusException(
	                    HttpStatus.CONFLICT, "Registration Number Already Exists");
	        }

	        existingVehicle.setRegistrationNumber(vehicle.getRegistrationNumber());
	    }

	    if (vehicle.getBrand() != null)
	        existingVehicle.setBrand(vehicle.getBrand());

	    if (vehicle.getModel() != null)
	        existingVehicle.setModel(vehicle.getModel());

	    if (vehicle.getManufacturingYear() != null)
	        existingVehicle.setManufacturingYear(vehicle.getManufacturingYear());

	    if (vehicle.getFuelType() != null)
	        existingVehicle.setFuelType(vehicle.getFuelType());

	    if (vehicle.getTransmissionType() != null)
	        existingVehicle.setTransmissionType(vehicle.getTransmissionType());

	    if (vehicle.getCategory() != null)
	        existingVehicle.setCategory(vehicle.getCategory());

	    if (vehicle.getSeatingCapacity() != null)
	        existingVehicle.setSeatingCapacity(vehicle.getSeatingCapacity());

	    if (vehicle.getRentPerDay() != null)
	        existingVehicle.setRentPerDay(vehicle.getRentPerDay());

	    if (vehicle.getImageUrl() != null)
	        existingVehicle.setImageUrl(vehicle.getImageUrl());

	    if (vehicle.getDescription() != null)
	        existingVehicle.setDescription(vehicle.getDescription());

	    if (vehicle.getStatus() != null)
	        existingVehicle.setStatus(vehicle.getStatus());

	    return vehiclerepo.save(existingVehicle);
	}
	@Override
	public List<Vehicle> getVehiclesByBrand(String brand) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehicleByBrand(brand);
	}
	@Override
	public List<Vehicle> getVehiclesByCategory(VehicleCategory category) {
		
		return vehiclerepo.findVehicleByCategory(category);
	}
	@Override
	public List<Vehicle> getVehiclesByFuelType(FuelType fuelType) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehicleByFuelType(fuelType);
	}
	@Override
	public List<Vehicle> getVehiclesByTransmissionType(TransmissionType transmissionType) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehicleByTransmissionType(transmissionType);
	}
	@Override
	public List<Vehicle> getVehiclesByRentRange(BigDecimal minRent, BigDecimal maxRent) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehiclesByRentPerDayBetween(minRent, maxRent);
	}
	@Override
	public List<Vehicle> getVehiclesBySeatingCapacity(Integer seatingCapacity) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehicleBySeatingCapacity(seatingCapacity);
	}
	@Override
	public List<Vehicle> getAvailableVehicles() {
		// TODO Auto-generated method stub
		List<Vehicle> vehicle = vehiclerepo.findAll();
		List<Vehicle> result = new ArrayList<>();
		for(Vehicle v : vehicle)
		{
			if(v.getStatus().equals(VehicleStatus.AVAILABLE))
			{
				result.add(v);
			}
		}
		return result;
	}
	@Override
	public List<Vehicle> getAvailableVehiclesByCategory(VehicleCategory category) {
		List<Vehicle> vehicle = vehiclerepo.findAll();
		List<Vehicle> result = new ArrayList<>();
		for(Vehicle v : vehicle)
		{
			if(v.getStatus().equals(VehicleStatus.AVAILABLE) && v.getCategory().equals(category))
			{
				result.add(v);
			}
		}
		return result;
	}
	@Override
	public void updateVehicleStatus(Integer vehicleId, VehicleStatus status) {
		Vehicle v = vehiclerepo.findById(vehicleId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle not found"));
		v.setStatus(status);	
		vehiclerepo.save(v);
		
	}
	@Override
	public boolean checkVehicleAvailability(Integer vehicleId) {
		Vehicle v = vehiclerepo.findById(vehicleId)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle not found"));
		if(v.getStatus().equals("AVAILABLE"))
		{
			return true;
		}
		return false;
	}
	@Override
	public Vehicle getVehicleByRegistrationNumber(String registrationNumber) {
		// TODO Auto-generated method stub
		return vehiclerepo.findVehicleByRegistrationNumber(registrationNumber);
	}
	@Override
	public long getVehicleCount() {

	    return vehiclerepo.count();
	}
	@Override
	public long getVehicleCountByStatus(VehicleStatus status) {
	    return vehiclerepo.countByStatus(status);
	}
	@Override
	public Vehicle updateVehicleStatus(Long vehicleId, VehicleStatus status) {
		Vehicle vehicle = vehiclerepo.findVehicleByVehicleId(vehicleId);
		if(vehicle == null)
		{
			throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Vehicle not found");
		}
		vehicle.setStatus(status);
		vehiclerepo.save(vehicle);
		return vehicle;
	}

	
}
