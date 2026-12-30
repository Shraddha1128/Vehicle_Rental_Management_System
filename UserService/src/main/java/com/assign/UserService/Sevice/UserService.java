
package com.assign.UserService.Sevice;

import java.util.List;
import com.assign.UserService.Entity.User;

public interface UserService {

    void registernewuser(User user);

    User getuserbyId(Integer id);

    User getuserbyEmail(String email);

    List<User> getallusers();

    User updateuserdetails(Integer id, User user);

    void deleteuser(Integer id);
}
