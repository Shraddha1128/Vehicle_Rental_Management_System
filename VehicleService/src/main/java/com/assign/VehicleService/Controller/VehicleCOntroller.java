package com.assign.VehicleService.Controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.assign.VehicleService.Entity.Vehicle;
import com.assign.VehicleService.Entity.Vehicle.FuelType;
import com.assign.VehicleService.Entity.Vehicle.TransmissionType;
import com.assign.VehicleService.Entity.Vehicle.VehicleCategory;
import com.assign.VehicleService.Entity.Vehicle.VehicleStatus;
import com.assign.VehicleService.Service.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleCOntroller {

	@Autowired
	private VehicleService vehicleservice;
	
	@PostMapping
	public String addVehicle(@RequestBody Vehicle vehicle)
	{
		vehicleservice.addVehicle(vehicle);
		return "Vehicle Registered Successfully";
	}
	
	@GetMapping
	public List<Vehicle> getAllVehicles()
	{
		return vehicleservice.getAllVehicles();
	}
	
	@GetMapping("/{id}")
	public Vehicle getVehicleById(@PathVariable Integer id)
	{
		return vehicleservice.getVehicleById(id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteVehicleById(@PathVariable Integer id)
	{
		vehicleservice.deleteVehicle(id);
		return "Vehicle Deleted Successfully";
	}
	
	@PutMapping("/{id}")
	public Vehicle updateVehicleById(@PathVariable Integer id,@RequestBody Vehicle vehicle)
	{
		return vehicleservice.updateVehicle(id, vehicle);
	}
	
	@GetMapping("/brand/{brand}")
	public List<Vehicle> getVehiclebrand(@PathVariable String brand)
	{
		return vehicleservice.getVehiclesByBrand(brand);
	}
	
	@GetMapping("/category/{category}")
	public List<Vehicle> getVehiclecategory(@PathVariable VehicleCategory category)
	{
		return vehicleservice.getVehiclesByCategory(category);
	}
	
	@GetMapping("/fueltype/{fueltype}")
	public List<Vehicle> getVehiclefueltype(@PathVariable FuelType fueltype)
	{
		return vehicleservice.getVehiclesByFuelType(fueltype);
	}
	
	@GetMapping("/transmissionType/{transmissionType}")
	public List<Vehicle> getVehicletransmissiontype(@PathVariable TransmissionType transmissionType)
	{
		return vehicleservice.getVehiclesByTransmissionType(transmissionType);
	}
	
	@GetMapping("/Rent")
	public List<Vehicle> getVehiclesByRentRange(
	        @RequestParam BigDecimal minRent,
	        @RequestParam BigDecimal maxRent) {

	    return vehicleservice.getVehiclesByRentRange(minRent, maxRent);
	}
	
	@GetMapping("/seatingcapacity/{seatingcapacity}")
	public List<Vehicle> getVehiclebyrent(@PathVariable Integer seatingcapacity)
	{
		return vehicleservice.getVehiclesBySeatingCapacity(seatingcapacity);
	}
	
	@GetMapping("/availablevehicle")
	public List<Vehicle> getAvailablevehicle()
	{
		return vehicleservice.getAvailableVehicles();
	}
	
	@GetMapping("/availablevehicle/{vehiclecategory}")
	public List<Vehicle> getAvailableVehiclesBycategory(@PathVariable VehicleCategory vehiclecategory)
	{
		return vehicleservice.getAvailableVehiclesByCategory(vehiclecategory);
	}
	
	@PutMapping("/status")
	public String updateVehiclestatus(@RequestParam Integer vehicleId,@RequestParam VehicleStatus status)
	{
		vehicleservice.updateVehicleStatus(vehicleId, status);
		return "Status updated Successfully";
	}
	
	@GetMapping("/checkavailability")
	public String checkVehicleavailability(@PathVariable Integer vehicleId)
	{
		if(vehicleservice.checkVehicleAvailability(vehicleId))
		{
			return "Vehicle is Available";
		}
		return "Vehicle is not Available";
	}
	
	@GetMapping("/regiNum/{reginum}")
	public Vehicle getVehicleByRegistrationNumber(@PathVariable String reginum)
	{
		return vehicleservice.getVehicleByRegistrationNumber(reginum);
	}
	
	@GetMapping("/vehiclecount")
	public long getVehicleCount() {
	    return vehicleservice.getVehicleCount();
	}
	
	@GetMapping("/vehiclecount/{status}")
	public long getVehicleCountByStatus(@PathVariable VehicleStatus status) {

	    return vehicleservice.getVehicleCountByStatus(status);
	}
	
	@PutMapping("/updatevehiclestatus/{vehicleId}")
	public Vehicle updateVehicleStatus(@PathVariable Long vehicleId,@RequestParam VehicleStatus status) {
		return vehicleservice.updateVehicleStatus(vehicleId, status);
	}
}
