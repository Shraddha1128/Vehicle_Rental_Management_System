package com.assign.UserService.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.UserService.Entity.User;
@Repository
public interface UserRepo extends JpaRepository<User, Integer> {

	

	User findUserByEmail(String email);

}
