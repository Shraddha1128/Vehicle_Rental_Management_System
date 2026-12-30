package com.assign.UserService.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assign.UserService.Entity.Role;
import com.assign.UserService.Entity.User;
@Repository
public interface RoleRepo extends JpaRepository<Role, Integer> {

	Optional<Role> findByRoleName(String roleName);

}
