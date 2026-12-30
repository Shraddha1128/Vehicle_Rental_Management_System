
package com.assign.UserService.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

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
    public User getUserById(@PathVariable Integer id) {
        return userservice.getuserbyId(id);
    }

    @GetMapping("/email/{email}")
    public User getUserByEmail(@PathVariable String email) {
        return userservice.getuserbyEmail(email);
    }

    @DeleteMapping("/{id}")
    public String deleteUserById(@PathVariable Integer id) {

        userservice.deleteuser(id);

        return "User Deleted Successfully";
    }

    @PutMapping("/{id}")
    public User updateUserById(
            @PathVariable Integer id,
            @RequestBody User user) {

        return userservice.updateuserdetails(id, user);
    }
}
