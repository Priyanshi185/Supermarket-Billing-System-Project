import java.awt.*;
import javax.swing.*;

public class LoginPage extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    
    public LoginPage() {
        setTitle("Supermarket Billing System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initializeComponents();
    }
    
    private void initializeComponents() {
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Title
        JLabel titleLabel = new JLabel("Supermarket Billing System", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Login form
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        formPanel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        formPanel.add(usernameField);
        
        formPanel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        formPanel.add(passwordField);
        
        JButton loginButton = new JButton("Login");
        JButton clearButton = new JButton("Clear");
        
        formPanel.add(loginButton);
        formPanel.add(clearButton);
        
        mainPanel.add(formPanel, BorderLayout.CENTER);
        
        // Button actions
        loginButton.addActionListener(e -> login());
        clearButton.addActionListener(e -> clearFields());
        
        // Enter key listener for login
        passwordField.addActionListener(e -> login());
        
        add(mainPanel);
    }
    
    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter both username and password");
            return;
        }
        
        if (DatabaseHelper.validateUser(username, password)) {
            // Login successful
            dispose();
            new HomePage().setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Invalid username or password");
        }
    }
    
    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
}
