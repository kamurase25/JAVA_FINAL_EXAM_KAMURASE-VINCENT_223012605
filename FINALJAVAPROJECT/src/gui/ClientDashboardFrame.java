package gui;
import model.User;
import model.Booking;
import dao.BookingDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class ClientDashboardFrame extends JFrame {

	    private User currentUser;
	    private BookingDAO bookingDAO;

	    public ClientDashboardFrame(User user) {
	        this.currentUser = user;
	        this.bookingDAO = new BookingDAO();
	        initializeUI();
	    }

	    private void initializeUI() {
	        setTitle("Client Dashboard - Transport Platform System");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(600, 400);
	        setLocationRelativeTo(null);

	        JPanel mainPanel = new JPanel(new BorderLayout());
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Welcome label
	        JLabel welcomeLabel = new JLabel("Welcome, " + currentUser.getFullName() + "!", JLabel.CENTER);
	        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
	        welcomeLabel.setForeground(new Color(0, 100, 0));

	        // Button panel
	        JPanel buttonPanel = new JPanel(new GridLayout(2, 1, 10, 10));
	        
	        JButton bookTicketButton = new JButton("Book Ticket");
	        JButton checkBookingButton = new JButton("Check My Bookings");
	        
	        bookTicketButton.setBackground(new Color(0, 100, 0));
	        bookTicketButton.setForeground(Color.WHITE);
	        bookTicketButton.setFont(new Font("Arial", Font.BOLD, 14));
	        
	        checkBookingButton.setBackground(new Color(70, 130, 180));
	        checkBookingButton.setForeground(Color.WHITE);
	        checkBookingButton.setFont(new Font("Arial", Font.BOLD, 14));

	        buttonPanel.add(bookTicketButton);
	        buttonPanel.add(checkBookingButton);

	        mainPanel.add(welcomeLabel, BorderLayout.NORTH);
	        mainPanel.add(buttonPanel, BorderLayout.CENTER);

	        add(mainPanel);

	        // Event listeners
	        bookTicketButton.addActionListener(e -> openBookingFrame());
	        checkBookingButton.addActionListener(e -> openCheckBookingsFrame());

	        setVisible(true);
	    }

	    private void openBookingFrame() {
	        new BookingFrame(currentUser);
	    }

	    private void openCheckBookingsFrame() {
	        List<Booking> bookings = bookingDAO.getBookingsByUserId(currentUser.getUserId());
	        
	        if (bookings.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "No bookings found!", "My Bookings", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }

	        StringBuilder sb = new StringBuilder();
	        sb.append("Your Bookings:\n\n");
	        for (Booking booking : bookings) {
	            sb.append("Booking ID: ").append(booking.getBookingId()).append("\n");
	            sb.append("Seat Number: ").append(booking.getSeatNumber()).append("\n");
	            sb.append("Status: ").append(booking.getStatus()).append("\n");
	            sb.append("Booking Date: ").append(booking.getBookingDate()).append("\n\n");
	        }

	        JTextArea textArea = new JTextArea(sb.toString());
	        textArea.setEditable(false);
	        JScrollPane scrollPane = new JScrollPane(textArea);
	        scrollPane.setPreferredSize(new Dimension(400, 300));
	        
	        JOptionPane.showMessageDialog(this, scrollPane, "My Bookings", JOptionPane.INFORMATION_MESSAGE);
	    }
	}

