package dao;
import model.Booking;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class BookingDAO {

	    public boolean createBooking(Booking booking) {
	        String sql = "INSERT INTO bookings (user_id, schedule_id, seat_number, status) VALUES (?, ?, ?, ?)";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setInt(1, booking.getUserId());
	            stmt.setInt(2, booking.getScheduleId());
	            stmt.setInt(3, booking.getSeatNumber());
	            stmt.setString(4, booking.getStatus());
	            
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public List<Booking> getBookingsByUserId(int userId) {
	        List<Booking> bookings = new ArrayList<>();
	        String sql = "SELECT * FROM bookings WHERE user_id = ?";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setInt(1, userId);
	            ResultSet rs = stmt.executeQuery();
	            
	            while (rs.next()) {
	                Booking booking = new Booking();
	                booking.setBookingId(rs.getInt("booking_id"));
	                booking.setUserId(rs.getInt("user_id"));
	                booking.setScheduleId(rs.getInt("schedule_id"));
	                booking.setSeatNumber(rs.getInt("seat_number"));
	                booking.setBookingDate(rs.getTimestamp("booking_date"));
	                booking.setStatus(rs.getString("status"));
	                bookings.add(booking);
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return bookings;
	    }
	}

