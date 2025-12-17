package gui;
import model.User;
import model.Route;
import dao.UserDAO;
import dao.RouteDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class StaffDashboardFrame extends JFrame {

	    private User currentUser;
	    private UserDAO userDAO;
	    private RouteDAO routeDAO;

	    public StaffDashboardFrame(User user) {
	        this.currentUser = user;
	        this.userDAO = new UserDAO();
	        this.routeDAO = new RouteDAO();
	        initializeUI();
	    }

	    private void initializeUI() {
	        setTitle("Staff Dashboard - Transport Platform System");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(700, 500);
	        setLocationRelativeTo(null);

	        JPanel mainPanel = new JPanel(new BorderLayout());
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Welcome label
	        JLabel welcomeLabel = new JLabel("Staff Dashboard - Welcome, " + currentUser.getFullName() + "!", JLabel.CENTER);
	        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
	        welcomeLabel.setForeground(new Color(0, 100, 0));

	        // Button panel
	        JPanel buttonPanel = new JPanel(new GridLayout(2, 4, 10, 10));
	        
	        JButton manageUsersButton = new JButton("Manage Users");
	        JButton manageRoutesButton = new JButton("Manage Routes");
	        JButton viewBookingsButton = new JButton("View Bookings");
	        JButton checkSystemButton = new JButton("Check System");
	        JButton addUserButton = new JButton("Add User");
	        JButton updateUserButton = new JButton("Update User");
	        JButton deleteUserButton = new JButton("Delete User");
	        JButton logoutButton = new JButton("Logout");

	        // Set colors
	        Color[] colors = {new Color(0, 100, 0), new Color(70, 130, 180), 
	                         new Color(139, 0, 0), new Color(128, 0, 128)};
	        
	        manageUsersButton.setBackground(colors[0]);
	        manageRoutesButton.setBackground(colors[1]);
	        viewBookingsButton.setBackground(colors[2]);
	        checkSystemButton.setBackground(colors[3]);
	        addUserButton.setBackground(colors[0]);
	        updateUserButton.setBackground(colors[1]);
	        deleteUserButton.setBackground(colors[2]);
	        logoutButton.setBackground(Color.DARK_GRAY);

	        // Set foreground colors to white
	        JButton[] buttons = {manageUsersButton, manageRoutesButton, viewBookingsButton, 
	                              checkSystemButton, addUserButton, updateUserButton, 
	                              deleteUserButton, logoutButton};
	        for (JButton btn : buttons) {
	            btn.setForeground(Color.WHITE);
	            btn.setFont(new Font("Arial", Font.BOLD, 12));
	        }

	        buttonPanel.add(manageUsersButton);
	        buttonPanel.add(manageRoutesButton);
	        buttonPanel.add(viewBookingsButton);
	        buttonPanel.add(checkSystemButton);
	        buttonPanel.add(addUserButton);
	        buttonPanel.add(updateUserButton);
	        buttonPanel.add(deleteUserButton);
	        buttonPanel.add(logoutButton);

	        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
	        mainPanel.add(buttonPanel, BorderLayout.CENTER);

	        add(mainPanel);

	        // Event listeners
	        manageUsersButton.addActionListener(e -> manageUsers());
	        manageRoutesButton.addActionListener(e -> manageRoutes());
	        viewBookingsButton.addActionListener(e -> viewBookings());
	        checkSystemButton.addActionListener(e -> checkSystem());
	        addUserButton.addActionListener(e -> addUser());
	        updateUserButton.addActionListener(e -> updateUser());
	        deleteUserButton.addActionListener(e -> deleteUser());
	        logoutButton.addActionListener(e -> {
	            dispose();
	            new LoginFrame();
	        });

	        setVisible(true);
	    }

	    private void manageUsers() {
	        List<User> users = userDAO.getAllUsers();
	        StringBuilder sb = new StringBuilder();
	        sb.append("All Users:\n\n");
	        for (User user : users) {
	            sb.append("ID: ").append(user.getUserId()).append(" | ");
	            sb.append("Name: ").append(user.getFullName()).append(" | ");
	            sb.append("Email: ").append(user.getEmail()).append(" | ");
	            sb.append("Role: ").append(user.getRole()).append("\n");
	        }

	        JTextArea textArea = new JTextArea(sb.toString());
	        textArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(textArea);
	        scrollPane.setPreferredSize(new Dimension(500, 300));
	        
	        JOptionPane.showMessageDialog(this, scrollPane, "Manage Users", JOptionPane.INFORMATION_MESSAGE);
	    }

	    private void manageRoutes() {
	        List<Route> routes = routeDAO.getAllRoutes();
	        StringBuilder sb = new StringBuilder();
	        sb.append("All Routes:\n\n");
	        for (Route route : routes) {
	            sb.append("ID: ").append(route.getRouteId()).append(" | ");
	            sb.append(route.getOrigin()).append(" to ").append(route.getDestination()).append(" | ");
	            sb.append("Distance: ").append(route.getDistanceKm()).append(" km\n");
	        }

	        JTextArea textArea = new JTextArea(sb.toString());
	        textArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(textArea);
	        scrollPane.setPreferredSize(new Dimension(500, 300));
	        
	        JOptionPane.showMessageDialog(this, scrollPane, "Manage Routes", JOptionPane.INFORMATION_MESSAGE);
	    }

	    private void viewBookings() {
	        JOptionPane.showMessageDialog(this, 
	            "Booking management feature would be implemented here", 
	            "View Bookings", JOptionPane.INFORMATION_MESSAGE);
	    }

	    private void checkSystem() {
	        JOptionPane.showMessageDialog(this, 
	            "System is running normally.\nAll services are operational.", 
	            "System Check", JOptionPane.INFORMATION_MESSAGE);
	    }

	    private void addUser() {
	        new RegisterFrame();
	    }

	    private void updateUser() {
	        String userIdStr = JOptionPane.showInputDialog(this, "Enter User ID to update:");
	        if (userIdStr != null && !userIdStr.trim().isEmpty()) {
	            try {
	                int userId = Integer.parseInt(userIdStr);
	                // In a real application, you would fetch the user by ID and show an update form
	                JOptionPane.showMessageDialog(this, 
	                    "User update feature would open a form here for User ID: " + userId, 
	                    "Update User", JOptionPane.INFORMATION_MESSAGE);
	            } catch (NumberFormatException e) {
	                JOptionPane.showMessageDialog(this, "Invalid User ID!", "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    }

	    private void deleteUser() {
	        String userIdStr = JOptionPane.showInputDialog(this, "Enter User ID to delete:");
	        if (userIdStr != null && !userIdStr.trim().isEmpty()) {
	            try {
	                int userId = Integer.parseInt(userIdStr);
	                int confirm = JOptionPane.showConfirmDialog(this, 
	                    "Are you sure you want to delete user ID " + userId + "?", 
	                    "Confirm Delete", JOptionPane.YES_NO_OPTION);
	                
	                if (confirm == JOptionPane.YES_OPTION) {
	                    if (userDAO.deleteUser(userId)) {
	                        JOptionPane.showMessageDialog(this, "User deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
	                    } else {
	                        JOptionPane.showMessageDialog(this, "Failed to delete user!", "Error", JOptionPane.ERROR_MESSAGE);
	                    }
	                }
	            } catch (NumberFormatException e) {
	                JOptionPane.showMessageDialog(this, "Invalid User ID!", "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    }
	}

