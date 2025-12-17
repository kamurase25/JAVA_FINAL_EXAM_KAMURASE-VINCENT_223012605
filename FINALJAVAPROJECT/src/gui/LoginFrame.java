package gui;
import model.User;
import dao.UserDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class LoginFrame extends JFrame {


	    private JTextField emailField;
	    private JPasswordField passwordField;
	    private JCheckBox staffCheckBox;
	    private JButton loginButton, registerButton;
	    private UserDAO userDAO;

	    public LoginFrame() {
	        userDAO = new UserDAO();
	        initializeUI();
	    }

	    private void initializeUI() {
	        setTitle("Transport Platform System - Login");
	        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	        setSize(400, 300);
	        setLocationRelativeTo(null);
	        setResizable(false);

	        // Main panel
	        JPanel mainPanel = new JPanel(new BorderLayout());
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        // Title
	        JLabel titleLabel = new JLabel("Transport Platform System", JLabel.CENTER);
	        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
	        titleLabel.setForeground(new Color(0, 100, 0));

	        // Form panel
	        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
	        
	        JLabel emailLabel = new JLabel("Email:");
	        emailField = new JTextField();
	        
	        JLabel passwordLabel = new JLabel("Password:");
	        passwordField = new JPasswordField();
	        
	        JLabel roleLabel = new JLabel("Staff Member:");
	        staffCheckBox = new JCheckBox();
	        
	        formPanel.add(emailLabel);
	        formPanel.add(emailField);
	        formPanel.add(passwordLabel);
	        formPanel.add(passwordField);
	        formPanel.add(roleLabel);
	        formPanel.add(staffCheckBox);
	        formPanel.add(new JLabel()); // Empty cell
	        formPanel.add(new JLabel()); // Empty cell

	        // Button panel
	        JPanel buttonPanel = new JPanel(new FlowLayout());
	        loginButton = new JButton("Login");
	        registerButton = new JButton("Register");
	        
	        loginButton.setBackground(new Color(0, 100, 0));
	        loginButton.setForeground(Color.WHITE);
	        registerButton.setBackground(new Color(70, 130, 180));
	        registerButton.setForeground(Color.WHITE);
	        
	        buttonPanel.add(loginButton);
	        buttonPanel.add(registerButton);

	        // Add components to main panel
	        mainPanel.add(titleLabel, BorderLayout.NORTH);
	        mainPanel.add(formPanel, BorderLayout.CENTER);
	        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

	        add(mainPanel);

	        // Event listeners
	        loginButton.addActionListener(new LoginButtonListener());
	        registerButton.addActionListener(new RegisterButtonListener());

	        setVisible(true);
	    }

	    private class LoginButtonListener implements ActionListener {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            String email = emailField.getText().trim();
	            String password = new String(passwordField.getPassword());
	            boolean isStaff = staffCheckBox.isSelected();

	            if (email.isEmpty() || password.isEmpty()) {
	                JOptionPane.showMessageDialog(LoginFrame.this, 
	                    "Please enter both email and password", "Error", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            User user = userDAO.getUserByEmail(email);
	            
	            if (user != null && user.getPasswordHash().equals(password)) {
	                // Check role
	                String expectedRole = isStaff ? "staff" : "passenger";
	                if (user.getRole().equals(expectedRole) || user.getRole().equals("admin")) {
	                    JOptionPane.showMessageDialog(LoginFrame.this, 
	                        "Login successful! Welcome " + user.getFullName(), "Success", JOptionPane.INFORMATION_MESSAGE);
	                    
	                    dispose(); // Close login window
	                    
	                    if (isStaff || user.getRole().equals("admin") || user.getRole().equals("staff")) {
	                        new StaffDashboardFrame(user);
	                    } else {
	                        new ClientDashboardFrame(user);
	                    }
	                } else {
	                    JOptionPane.showMessageDialog(LoginFrame.this, 
	                        "Role mismatch! Please check the staff checkbox if you are staff member.", "Error", JOptionPane.ERROR_MESSAGE);
	                }
	            } else {
	                JOptionPane.showMessageDialog(LoginFrame.this, 
	                    "Invalid email or password", "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    }

	    private class RegisterButtonListener implements ActionListener {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            new RegisterFrame();
	        }
	    }
	}

