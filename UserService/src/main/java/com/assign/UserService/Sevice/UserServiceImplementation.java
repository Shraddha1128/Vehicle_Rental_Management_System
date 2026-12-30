
package com.assign.UserService.Sevice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.UserService.Entity.Role;
import com.assign.UserService.Entity.User;
import com.assign.UserService.Repository.RoleRepo;
import com.assign.UserService.Repository.UserRepo;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepo userrepo;

    @Autowired
    private RoleRepo roleRepo;

    @Override
    public void registernewuser(User user) {

        if (userrepo.findUserByEmail(user.getEmail()) != null) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Email already registered");
        }

        Role role = roleRepo.findByRoleName(user.getRole().getRoleName())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Role not found"));

        user.setRole(role);

        userrepo.save(user);
    }

    @Override
    public User getuserbyId(Integer id) {

        return userrepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"));
    }

    @Override
    public User getuserbyEmail(String email) {

        User user = userrepo.findUserByEmail(email);

        if (user == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "User not found");
        }

        return user;
    }

    @Override
    public List<User> getallusers() {
        return userrepo.findAll();
    }

    @Override
    public User updateuserdetails(Integer id, User user) {

        User existingUser = userrepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"));

        if (user.getName() != null) {
            existingUser.setName(user.getName());
        }

        if (user.getEmail() != null) {

            User emailUser = userrepo.findUserByEmail(user.getEmail());

            if (emailUser != null &&
                !emailUser.getUserId().equals(id)) {

                throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Email already registered");
            }

            existingUser.setEmail(user.getEmail());
        }

        if (user.getMobile() != null) {
            existingUser.setMobile(user.getMobile());
        }

        if (user.getPassword() != null) {
            existingUser.setPassword(user.getPassword());
        }

        if (user.getRole() != null) {

            Role role = roleRepo.findByRoleName(
                    user.getRole().getRoleName())
                    .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Role not found"));

            existingUser.setRole(role);
        }

        return userrepo.save(existingUser);
    }

    @Override
    public void deleteuser(Integer id) {

        User user = userrepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"));

        userrepo.delete(user);
    }
}
