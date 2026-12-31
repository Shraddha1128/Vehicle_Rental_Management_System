package com.assign.BookingService.OpenFeignConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.assign.BookingService.DTO.VehicleDTO;
import com.assign.BookingService.DTO.VehicleDTO.VehicleStatus;

@FeignClient(
		name="VEHICLE-SERVICE",
		url="http://localhost:8082"
		)

public interface VehicleFeignClient {

	@GetMapping("/api/vehicles/{vehicleId}")
	public VehicleDTO getVehicleByVehicleId(@PathVariable Long vehicleId);
	
	@PutMapping("/api/vehicles/updatevehiclestatus/{vehicleId}")
	public VehicleDTO updateVehicleStatus(@PathVariable Long vehicleId,@RequestParam VehicleStatus status) ;
}
