package com.assign.BookingService.DTO;



import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoleDTO {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer roleId;

	    private String roleName;
}
