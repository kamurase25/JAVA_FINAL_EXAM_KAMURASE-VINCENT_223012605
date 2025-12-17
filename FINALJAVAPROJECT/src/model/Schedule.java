package model;
import java.sql.Timestamp;
public class Schedule {

	    private int scheduleId;
	    private int busId;
	    private int routeId;
	    private int driverId;
	    private Timestamp departureTime;
	    private Timestamp arrivalTime;
	    private double fare;
	    
	    public Schedule() {}
	    
	    public Schedule(int busId, int routeId, int driverId, Timestamp departureTime, Timestamp arrivalTime, double fare) {
	        this.busId = busId;
	        this.routeId = routeId;
	        this.driverId = driverId;
	        this.departureTime = departureTime;
	        this.arrivalTime = arrivalTime;
	        this.fare = fare;
	    }
	    
	    // Getters and Setters
	    public int getScheduleId() { return scheduleId; }
	    public void setScheduleId(int scheduleId) { this.scheduleId = scheduleId; }
	    public int getBusId() { return busId; }
	    public void setBusId(int busId) { this.busId = busId; }
	    public int getRouteId() { return routeId; }
	    public void setRouteId(int routeId) { this.routeId = routeId; }
	    public int getDriverId() { return driverId; }
	    public void setDriverId(int driverId) { this.driverId = driverId; }
	    public Timestamp getDepartureTime() { return departureTime; }
	    public void setDepartureTime(Timestamp departureTime) { this.departureTime = departureTime; }
	    public Timestamp getArrivalTime() { return arrivalTime; }
	    public void setArrivalTime(Timestamp arrivalTime) { this.arrivalTime = arrivalTime; }
	    public double getFare() { return fare; }
	    public void setFare(double fare) { this.fare = fare; }
	}

