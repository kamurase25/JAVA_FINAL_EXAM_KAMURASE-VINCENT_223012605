package model;
public class Bus {

	    private int busId;
	    private String busNumber;
	    private int capacity;
	    private String busType;
	    private String status;
	    
	    public Bus() {}
	    
	    public Bus(String busNumber, int capacity, String busType, String status) {
	        this.busNumber = busNumber;
	        this.capacity = capacity;
	        this.busType = busType;
	        this.status = status;
	    }
	    
	    // Getters and Setters
	    public int getBusId() { return busId; }
	    public void setBusId(int busId) { this.busId = busId; }
	    public String getBusNumber() { return busNumber; }
	    public void setBusNumber(String busNumber) { this.busNumber = busNumber; }
	    public int getCapacity() { return capacity; }
	    public void setCapacity(int capacity) { this.capacity = capacity; }
	    public String getBusType() { return busType; }
	    public void setBusType(String busType) { this.busType = busType; }
	    public String getStatus() { return status; }
	    public void setStatus(String status) { this.status = status; }
	    
	    @Override
	    public String toString() {
	        return busNumber + " (" + busType + ") - Capacity: " + capacity;
	    }
	}

