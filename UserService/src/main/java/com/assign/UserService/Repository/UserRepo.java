package com.assign.UserService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.UserService.Entity.Role;
import com.assign.UserService.Entity.User;
@Repository
public interface UserRepo extends JpaRepository<User, Long> {

	

	User findUserByEmail(String email);

	

}
