
package com.assign.UserService.Sevice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.assign.UserService.DTO.LoginRequest;
import com.assign.UserService.DTO.LoginResponse;
import com.assign.UserService.Entity.Role;
import com.assign.UserService.Entity.User;
import com.assign.UserService.Repository.RoleRepo;
import com.assign.UserService.Repository.UserRepo;
import com.assign.UserService.Security.JwtUtil;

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
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(role);

        userrepo.save(user);
    }

    @Override
    public User getuserbyId(Long id) {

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
    public User updateuserdetails(Long id, User user) {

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
            existingUser.setPassword(passwordEncoder.encode(user.getPassword()));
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
    public void deleteuser(Long id) {

        User user = userrepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found"));

        userrepo.delete(user);
    }
    
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Override
    public LoginResponse login(LoginRequest request) {

        User user = userrepo.findUserByEmail(request.getEmail());

        if (user == null) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED, "Invalid email or password");
        }
        

        String token = jwtUtil.generateToken(user.getEmail());

        return new LoginResponse(
                token,
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getRole().getRoleName()
        );
    }
    
    
    
}
