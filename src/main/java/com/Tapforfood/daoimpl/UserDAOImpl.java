
package com.Tapforfood.daoimpl;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;
import com.Tapforfood.dao.UserDAO;
import com.Tapforfood.model.User;
import com.Tapforfood.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    // Register User
	@Override
	public boolean registerUser(User user) {

	    String userSql = "INSERT INTO users(full_name,email,phone_number,password,default_delivery_address) VALUES(?,?,?,?,?)";
	    String cartSql = "INSERT INTO cart(user_id) VALUES(?)";

	    try (
	        Connection con = DBConnection.getConnection();
	        PreparedStatement userPs = con.prepareStatement(userSql, PreparedStatement.RETURN_GENERATED_KEYS);
	    ) {

	        userPs.setString(1, user.getFullName());
	        userPs.setString(2, user.getEmail());
	        userPs.setString(3, user.getPhoneNumber());

	        String hashedPassword = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());

	        userPs.setString(4, hashedPassword);
	        userPs.setString(5, user.getDefaultDeliveryAddress());

	        int rows = userPs.executeUpdate();

	        if (rows > 0) {

	            ResultSet rs = userPs.getGeneratedKeys();

	            if (rs.next()) {

	                int userId = rs.getInt(1);

	                PreparedStatement cartPs = con.prepareStatement(cartSql);

	                cartPs.setInt(1, userId);

	                cartPs.executeUpdate();
	            }

	            return true;
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return false;
	}

    // Login User
    @Override
    public User loginUser(String email, String password) {

        User user = null;

        String sql = "SELECT * FROM users WHERE email=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, email);
       

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String storedPassword = rs.getString("password");

                // Verify the entered password against the hashed password
                if (BCrypt.checkpw(password, storedPassword)) {

                    user = new User();

                    user.setUserId(rs.getInt("user_id"));
                    user.setFullName(rs.getString("full_name"));
                    user.setEmail(rs.getString("email"));
                    user.setPhoneNumber(rs.getString("phone_number"));
                    user.setPassword(storedPassword);
                    user.setDefaultDeliveryAddress(rs.getString("default_delivery_address"));
                    user.setRole(rs.getString("role"));
                }
            }
        }catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    // Get User By ID
    @Override
    public User getUserById(int userId) {

        User user = null;

        String sql = "SELECT * FROM users WHERE user_id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNumber(rs.getString("phone_number"));
                user.setPassword(rs.getString("password"));
                user.setDefaultDeliveryAddress(rs.getString("default_delivery_address"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
    
    @Override
    public int getUserCount() {

        int count = 0;

        String sql = "SELECT COUNT(*) FROM users WHERE role='CUSTOMER'";

        try (
                Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();
        ) {

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM users ORDER BY user_id DESC";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
        ) {

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNumber(rs.getString("phone_number"));
                user.setRole(rs.getString("role"));

                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
    @Override
    public boolean deleteUser(int userId) {

        String sql = "DELETE FROM users WHERE user_id=?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setInt(1, userId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    @Override
    public List<User> searchUsers(String keyword) {

        List<User> users = new ArrayList<>();

        String sql =
            "SELECT * FROM users " +
            "WHERE full_name LIKE ? OR email LIKE ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
        ) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("user_id"));
                user.setFullName(rs.getString("full_name"));
                user.setEmail(rs.getString("email"));
                user.setPhoneNumber(rs.getString("phone_number"));
                user.setRole(rs.getString("role"));

                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}