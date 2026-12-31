
package com.assign.UserService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assign.UserService.DTO.LoginRequest;
import com.assign.UserService.DTO.LoginResponse;
import com.assign.UserService.Entity.User;
import com.assign.UserService.Sevice.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userservice;

    @GetMapping
    public List<User> getAllUsers() {
        return userservice.getallusers();
    }

    @PostMapping
    public String registerNewUser(@RequestBody User user) {

        if (user == null) {
            return "Provide Valid User Info";
        }

        userservice.registernewuser(user);

        return "User Registered Successfully";
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userservice.getuserbyId(id);
    }

    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userservice.getuserbyEmail(email);
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable Long id) {

        userservice.deleteuser(id);

        return "User Deleted Successfully";
    }

    @PutMapping("/{id}")
    public User updateUserById(
            @PathVariable Long id,
            @RequestBody User user) {

        return userservice.updateuserdetails(id, user);
    }
    
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return userservice.login(request);
    }
}
