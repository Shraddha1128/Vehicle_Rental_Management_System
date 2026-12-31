
package com.assign.UserService.Sevice;

import java.util.List;

import com.assign.UserService.DTO.LoginRequest;
import com.assign.UserService.DTO.LoginResponse;
import com.assign.UserService.Entity.User;

public interface UserService {

    void registernewuser(User user);

    User getuserbyId(Long id);

    User getuserbyEmail(String email);

    List<User> getallusers();

    User updateuserdetails(Long id, User user);

    void deleteuser(Long id);
    
    LoginResponse login(LoginRequest request);
}
