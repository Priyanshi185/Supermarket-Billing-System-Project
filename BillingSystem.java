import javax.swing.*;


public class BillingSystem {
    public static void main(String[] args) {
        // Initialize database
        DatabaseHelper.initializeDatabase();
        
        // Create and show the login page directly
        JFrame loginPage = new LoginPage();
        loginPage.setVisible(true);
    }
}