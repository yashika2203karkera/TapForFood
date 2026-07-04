
package com.Tapforfood.dao;
import java.util.ArrayList;
import java.util.List;
import com.Tapforfood.model.User;

public interface UserDAO {

    boolean registerUser(User user);

    User loginUser(String email, String password);

    User getUserById(int userId);

    public int getUserCount();
    
    List<User> getAllUsers();
    
    boolean deleteUser(int userId);

    List<User> searchUsers(String keyword);
    }