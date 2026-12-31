package com.assign.BookingService.OpenFeignConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.assign.BookingService.DTO.UserDTO;

@FeignClient(name = "USER-SERVICE", url = "http://localhost:8081")
public interface UserFeignClient {

    @GetMapping("/api/users/{userId}")
    UserDTO getUserByUserId(@PathVariable Long userId);
}
