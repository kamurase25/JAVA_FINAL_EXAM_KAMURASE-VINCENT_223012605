package model;
import java.sql.Timestamp;
public class Booking {

	    private int bookingId;
	    private int userId;
	    private int scheduleId;
	    private int seatNumber;
	    private Timestamp bookingDate;
	    private String status;
	    
	    public Booking() {}
	    
	    public Booking(int userId, int scheduleId, int seatNumber, String status) {
	        this.userId = userId;
	        this.scheduleId = scheduleId;
	        this.seatNumber = seatNumber;
	        this.status = status;
	    }
	    
	    // Getters and Setters
	    public int getBookingId() { return bookingId; }
	    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
	    public int getUserId() { return userId; }
	    public void setUserId(int userId) { this.userId = userId; }
	    public int getScheduleId() { return scheduleId; }
	    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }
	    public int getSeatNumber() { return seatNumber; }
	    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
	    public Timestamp getBookingDate() { return bookingDate; }
	    public void setBookingDate(Timestamp bookingDate) { this.bookingDate = bookingDate; }
	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }
	}

