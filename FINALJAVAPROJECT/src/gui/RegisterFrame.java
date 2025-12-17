package gui;
import model.User;
import dao.UserDAO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterFrame extends JFrame {

	    private JTextField fullNameField, emailField, phoneField;
	    private JPasswordField passwordField;
	    private JComboBox<String> roleComboBox;
	    private JButton registerButton, cancelButton;
	    private UserDAO userDAO;

	    public RegisterFrame() {
	        userDAO = new UserDAO();
	        initializeUI();
	    }

	    private void initializeUI() {
	        setTitle("Register New User");
	        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	        setSize(400, 350);
	        setLocationRelativeTo(null);
	        setResizable(false);

	        JPanel mainPanel = new JPanel(new BorderLayout());
	        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

	        JLabel titleLabel = new JLabel("User Registration", JLabel.CENTER);
	        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

	        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
	        
	        formPanel.add(new JLabel("Full Name:"));
	        fullNameField = new JTextField();
	        formPanel.add(fullNameField);
	        
	        formPanel.add(new JLabel("Email:"));
	        emailField = new JTextField();
	        formPanel.add(emailField);
	        
	        formPanel.add(new JLabel("Password:"));
	        passwordField = new JPasswordField();
	        formPanel.add(passwordField);
	        
	        formPanel.add(new JLabel("Phone:"));
	        phoneField = new JTextField();
	        formPanel.add(phoneField);
	        
	        formPanel.add(new JLabel("Role:"));
	        roleComboBox = new JComboBox<>(new String[]{"passenger", "staff"});
	        formPanel.add(roleComboBox);

	        JPanel buttonPanel = new JPanel(new FlowLayout());
	        registerButton = new JButton("Register");
	        cancelButton = new JButton("Cancel");
	        
	        registerButton.setBackground(new Color(0, 100, 0));
	        registerButton.setForeground(Color.WHITE);
	        cancelButton.setBackground(Color.GRAY);
	        cancelButton.setForeground(Color.WHITE);
	        
	        buttonPanel.add(registerButton);
	        buttonPanel.add(cancelButton);

	        mainPanel.add(titleLabel, BorderLayout.NORTH);
	        mainPanel.add(formPanel, BorderLayout.CENTER);
	        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

	        add(mainPanel);

	        registerButton.addActionListener(new RegisterButtonListener());
	        cancelButton.addActionListener(e -> dispose());

	        setVisible(true);
	    }

	    private class RegisterButtonListener implements ActionListener {
	        @Override
	        public void actionPerformed(ActionEvent e) {
	            String fullName = fullNameField.getText().trim();
	            String email = emailField.getText().trim();
	            String password = new String(passwordField.getPassword());
	            String phone = phoneField.getText().trim();
	            String role = (String) roleComboBox.getSelectedItem();

	            if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
	                JOptionPane.showMessageDialog(RegisterFrame.this, 
	                    "Please fill all required fields", "Error", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            // Check if email already exists
	            if (userDAO.getUserByEmail(email) != null) {
	                JOptionPane.showMessageDialog(RegisterFrame.this, 
	                    "Email already exists", "Error", JOptionPane.ERROR_MESSAGE);
	                return;
	            }

	            User user = new User(fullName, email, password, phone, role);
	            
	            if (userDAO.createUser(user)) {
	                JOptionPane.showMessageDialog(RegisterFrame.this, 
	                    "Registration successful! You can now login.", "Success", JOptionPane.INFORMATION_MESSAGE);
	                dispose();
	            } else {
	                JOptionPane.showMessageDialog(RegisterFrame.this, 
	                    "Registration failed", "Error", JOptionPane.ERROR_MESSAGE);
	            }
	        }
	    }
	}

