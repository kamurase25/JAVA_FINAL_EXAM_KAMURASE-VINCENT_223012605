package model;
import java.sql.Time;
public class Route {

	    private int routeId;
	    private String origin;
	    private String destination;
	    private double distanceKm;
	    private Time estimatedTime;
	    
	    public Route() {}
	    
	    public Route(String origin, String destination, double distanceKm, Time estimatedTime) {
	        this.origin = origin;
	        this.destination = destination;
	        this.distanceKm = distanceKm;
	        this.estimatedTime = estimatedTime;
	    }
	    
	    // Getters and Setters
	    public int getRouteId() { return routeId; }
	    public void setRouteId(int routeId) { this.routeId = routeId; }
	    public String getOrigin() { return origin; }
	    public void setOrigin(String origin) { this.origin = origin; }
	    public String getDestination() { return destination; }
	    public void setDestination(String destination) { this.destination = destination; }
	    public double getDistanceKm() { return distanceKm; }
	    public void setDistanceKm(double distanceKm) { this.distanceKm = distanceKm; }
	    public Time getEstimatedTime() { return estimatedTime; }
	    public void setEstimatedTime(Time estimatedTime) { this.estimatedTime = estimatedTime; }
	    
	    @Override
	    public String toString() {
	        return origin + " to " + destination + " (" + distanceKm + " km)";
	    }
	}

