package com.assign.BookingService.DTO;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;



import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long userId;
	private String name;
	private String email;
	
	private String mobile;
	@CreationTimestamp
	private LocalDateTime created_at;
	
	@ManyToOne
	@JoinColumn(name = "role_id")
	private RoleDTO role;
}
