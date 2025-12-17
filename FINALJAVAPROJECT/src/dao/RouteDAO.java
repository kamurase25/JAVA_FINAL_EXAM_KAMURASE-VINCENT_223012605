package dao;
import model.Route;
import util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RouteDAO {

	    public List<Route> getAllRoutes() {
	        List<Route> routes = new ArrayList<>();
	        String sql = "SELECT * FROM routes";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {
	            
	            while (rs.next()) {
	                Route route = new Route();
	                route.setRouteId(rs.getInt("route_id"));
	                route.setOrigin(rs.getString("origin"));
	                route.setDestination(rs.getString("destination"));
	                route.setDistanceKm(rs.getDouble("distance_km"));
	                route.setEstimatedTime(rs.getTime("estimated_time"));
	                routes.add(route);
	            }
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return routes;
	    }
	    
	    public boolean addRoute(Route route) {
	        String sql = "INSERT INTO routes (origin, destination, distance_km, estimated_time) VALUES (?, ?, ?, ?)";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setString(1, route.getOrigin());
	            stmt.setString(2, route.getDestination());
	            stmt.setDouble(3, route.getDistanceKm());
	            stmt.setTime(4, route.getEstimatedTime());
	            
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public boolean updateRoute(Route route) {
	        String sql = "UPDATE routes SET origin=?, destination=?, distance_km=?, estimated_time=? WHERE route_id=?";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setString(1, route.getOrigin());
	            stmt.setString(2, route.getDestination());
	            stmt.setDouble(3, route.getDistanceKm());
	            stmt.setTime(4, route.getEstimatedTime());
	            stmt.setInt(5, route.getRouteId());
	            
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	    
	    public boolean deleteRoute(int routeId) {
	        String sql = "DELETE FROM routes WHERE route_id=?";
	        
	        try (Connection conn = DatabaseConnection.getConnection();
	             PreparedStatement stmt = conn.prepareStatement(sql)) {
	            
	            stmt.setInt(1, routeId);
	            return stmt.executeUpdate() > 0;
	            
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return false;
	        }
	    }
	}

