package dao;
import model.User;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class UserDAO {

	    public boolean createUser(User user) {
	        String sql = "INSERT INTO users (full_name, email, password_hash, phone, role) VALUES (?, ?, ?, ?, ?)";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setString(1, user.getFullName());
	            stmt.setString(2, user.getEmail());
	            stmt.setString(3, user.getPasswordHash());
	            stmt.setString(4, user.getPhone());
	            stmt.setString(5, user.getRole());
	            
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public User getUserByEmail(String email) {
	        String sql = "SELECT * FROM users WHERE email = ?";
	        User user = null;
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setString(1, email);
	            ResultSet rs = stmt.executeQuery();
	            
	            if (rs.next()) {
	                user = new User();
	                user.setUserId(rs.getInt("user_id"));
	                user.setFullName(rs.getString("full_name"));
	                user.setEmail(rs.getString("email"));
	                user.setPasswordHash(rs.getString("password_hash"));
	                user.setPhone(rs.getString("phone"));
	                user.setRole(rs.getString("role"));
	                user.setCreatedAt(rs.getTimestamp("created_at"));
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return user;
	    }
	    
	    public List<User> getAllUsers() {
	        List<User> users = new ArrayList<>();
	        String sql = "SELECT * FROM users";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            
	            while (rs.next()) {
	                User user = new User();
	                user.setUserId(rs.getInt("user_id"));
	                user.setFullName(rs.getString("full_name"));
	                user.setEmail(rs.getString("email"));
	                user.setPasswordHash(rs.getString("password_hash"));
	                user.setPhone(rs.getString("phone"));
	                user.setRole(rs.getString("role"));
	                user.setCreatedAt(rs.getTimestamp("created_at"));
	                users.add(user);
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return users;
	    }
	    
	    public boolean updateUser(User user) {
	        String sql = "UPDATE users SET full_name=?, email=?, phone=?, role=? WHERE user_id=?";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setString(1, user.getFullName());
	            stmt.setString(2, user.getEmail());
	            stmt.setString(3, user.getPhone());
	            stmt.setString(4, user.getRole());
	            stmt.setInt(5, user.getUserId());
	            
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public boolean deleteUser(int userId) {
	        String sql = "DELETE FROM users WHERE user_id=?";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setInt(1, userId);
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	}

