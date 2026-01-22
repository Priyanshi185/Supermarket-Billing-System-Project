import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class CheckoutPage extends JFrame {
    private List<CartItem> cart;
    private HomePage homePage;
    private JTextArea receiptArea;
    
    public CheckoutPage(List<CartItem> cart, HomePage homePage) {
        this.cart = cart;
        this.homePage = homePage;
        
        setTitle("Checkout - Supermarket Billing System");
        setSize(500, 600);
        setLocationRelativeTo(homePage);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        
        initializeComponents();
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Receipt area
        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        
        JScrollPane scrollPane = new JScrollPane(receiptArea);
        add(scrollPane, BorderLayout.CENTER);
        
        // Buttons - REMOVED EMAIL BUTTON
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5)); 
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton printButton = new JButton("Print Receipt");
        JButton closeButton = new JButton("Close");
        
        buttonPanel.add(printButton);
        buttonPanel.add(closeButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Generate receipt
        generateReceipt();
        
        // Button actions - REMOVED EMAIL ACTION
        printButton.addActionListener(e -> printReceipt());
        closeButton.addActionListener(e -> closeApplication());
    }
    
    private void generateReceipt() {
        StringBuilder receipt = new StringBuilder();
        double total = 0;
        double taxRate = 0.05; // 5% tax
        
        // Header
        receipt.append("          SUPERMARKET STORE\n");
        receipt.append("        123 Main Street, City\n");
        receipt.append("          Phone: +91 9723126835\n");
        receipt.append("=================================\n");
        receipt.append("Date: ").append(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())).append("\n");
        receipt.append("---------------------------------\n\n");
        
        // Items
        receipt.append(String.format("%-20s %3s %8s %8s\n", "Item", "Qty", "Price", "Total"));
        receipt.append("---------------------------------\n");
        
        for (CartItem item : cart) {
            receipt.append(String.format("%-20s %3d %8.2f %8.2f\n", 
                item.getProduct().getName(),
                item.getQuantity(),
                item.getProduct().getPrice(),
                item.getTotalPrice()));
            total += item.getTotalPrice();
        }
        
        // Calculations
        double tax = total * taxRate;
        double finalTotal = total + tax;
        
        receipt.append("\n---------------------------------\n");
        receipt.append(String.format("%-20s %18.2f\n", "Subtotal:", total));
        receipt.append(String.format("%-20s %18.2f\n", "Tax (5%):", tax));
        receipt.append(String.format("%-20s %18.2f\n", "TOTAL:", finalTotal));
        receipt.append("=================================\n");
        receipt.append("        THANK YOU FOR SHOPPING!\n");
        receipt.append("        HAVE A NICE DAY!\n");
        
        receiptArea.setText(receipt.toString());
    }
    
    private void printReceipt() {
        try {
            receiptArea.print();
            JOptionPane.showMessageDialog(this, "Receipt sent to printer!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error printing receipt: " + ex.getMessage());
        }
    }
    
    private void closeApplication() {
        dispose();
        homePage.dispose();
        System.exit(0);
    }
}
