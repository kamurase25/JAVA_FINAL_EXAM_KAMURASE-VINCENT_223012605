package gui;
import model.User;
import model.Route;
import model.Booking;
import dao.RouteDAO;
import dao.BookingDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class BookingFrame extends JFrame {

	    private User currentUser;
	    private RouteDAO routeDAO;
	    private BookingDAO bookingDAO;
	    private JComboBox<Route> routeComboBox;
	    private JTextField seatNumberField;
	    private JButton bookButton, payButton;

	    public BookingFrame(User user) {
	        this.currentUser = user;
	        this.routeDAO = new RouteDAO();
	        this.bookingDAO = new BookingDAO();
	        initializeUI();
	    }

	    private void initializeUI() {
	        setTitle("Book Ticket");
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setSize(500, 400);
	        setLocationRelativeTo(null);
	        setResizable(false);

	        JPanel mainPanel = new JPanel(new BorderLayout());
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        JLabel titleLabel = new JLabel("Book Your Ticket", JLabel.CENTER);
	        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

	        // Form panel
	        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
	        
	        formPanel.add(new JLabel("Select Route:"));
	        List<Route> routes = routeDAO.getAllRoutes();
	        routeComboBox = new JComboBox<>(routes.toArray(new Route[0]));
	        formPanel.add(routeComboBox);
	        
	        formPanel.add(new JLabel("Seat Number:"));
	        seatNumberField = new JTextField();
	        formPanel.add(seatNumberField);
	        
	        formPanel.add(new JLabel("Passenger Info:"));
	        JButton infoButton = new JButton("Add Passenger Info");
	        formPanel.add(infoButton);
	        
	        formPanel.add(new JLabel("Actions:"));
	        JPanel actionPanel = new JPanel(new FlowLayout());
	        bookButton = new JButton("Book Ticket");
	        payButton = new JButton("Pay Now");
	        
	        bookButton.setBackground(new Color(0, 100, 0));
	        bookButton.setForeground(Color.WHITE);
	        payButton.setBackground(new Color(70, 130, 180));
	        payButton.setForeground(Color.WHITE);
	        
	        actionPanel.add(bookButton);
	        actionPanel.add(payButton);
	        formPanel.add(actionPanel);

	        mainPanel.add(titleLabel, BorderLayout.NORTH);
	        mainPanel.add(formPanel, BorderLayout.CENTER);

	        add(mainPanel);

	        // Event listeners
	        infoButton.addActionListener(e -> addPassengerInfo());
	        bookButton.addActionListener(e -> bookTicket());
	        payButton.addActionListener(e -> processPayment());

	        setVisible(true);
	    }

	    private void addPassengerInfo() {
	        JTextField nameField = new JTextField(currentUser.getFullName());
	        JTextField emailField = new JTextField(currentUser.getEmail());
	        JTextField phoneField = new JTextField(currentUser.getPhone());

	        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
	        panel.add(new JLabel("Full Name:"));
	        panel.add(nameField);
	        panel.add(new JLabel("Email:"));
	        panel.add(emailField);
	        panel.add(new JLabel("Phone:"));
	        panel.add(phoneField);

	        int result = JOptionPane.showConfirmDialog(this, panel, "Passenger Information", 
	            JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

	        if (result == JOptionPane.OK_OPTION) {
	            JOptionPane.showMessageDialog(this, "Passenger information saved!", "Success", 
	                JOptionPane.INFORMATION_MESSAGE);
	        }
	    }

	    private void bookTicket() {
	        try {
	            Route selectedRoute = (Route) routeComboBox.getSelectedItem();
	            int seatNumber = Integer.parseInt(seatNumberField.getText().trim());

	            if (selectedRoute == null) {
	                JOptionPane.showMessageDialog(this, "Please select a route", "Error", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            // For demo, using schedule_id as 1. In real app, you'd have proper schedule selection
	            Booking booking = new Booking(currentUser.getUserId(), 1, seatNumber, "booked");
	            
	            if (bookingDAO.createBooking(booking)) {
	                JOptionPane.showMessageDialog(this, 
	                    "Ticket booked successfully!\nSeat: " + seatNumber + "\nRoute: " + selectedRoute, 
	                    "Booking Confirmation", JOptionPane.INFORMATION_MESSAGE);
	            } else {
	                JOptionPane.showMessageDialog(this, "Failed to book ticket", "Error", JOptionPane.ERROR_MESSAGE);
	            }

	        } catch (NumberFormatException e) {
	            JOptionPane.showMessageDialog(this, "Please enter a valid seat number", "Error", JOptionPane.ERROR_MESSAGE);
	        }
	    }

	    private void processPayment() {
	        Route selectedRoute = (Route) routeComboBox.getSelectedItem();
	        if (selectedRoute == null) {
	            JOptionPane.showMessageDialog(this, "Please select a route first", "Error", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        // Demo payment amount
	        double amount = 25.00; // This would come from schedule fare in real app
	        
	        int confirm = JOptionPane.showConfirmDialog(this, 
	            "Proceed with payment of $" + amount + " for route: " + selectedRoute + "?", 
	            "Payment Confirmation", JOptionPane.YES_NO_OPTION);
	        
	        if (confirm == JOptionPane.YES_OPTION) {
	            JOptionPane.showMessageDialog(this, 
	                "Payment successful!\nThank you for your booking.", 
	                "Payment Complete", JOptionPane.INFORMATION_MESSAGE);
	        }
	    }
	}

