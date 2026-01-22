import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class HomePage extends JFrame {
    private List<Product> products;
    private List<CartItem> cart;
    private JPanel productsPanel;
    private JTextArea cartArea;
    private JLabel totalLabel;
    
    public HomePage() {
        setTitle("Supermarket Billing System - Home");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700); // Reduced width since no images
        setLocationRelativeTo(null);
        
        products = new ArrayList<>();
        cart = new ArrayList<>();
        
        loadProducts();
        initializeComponents();
    }
    
    private void loadProducts() {
        // Get products from DatabaseHelper
        products = DatabaseHelper.getAllProducts();
        System.out.println("Loaded " + products.size() + " products");
    }
    
    private void initializeComponents() {
        setLayout(new BorderLayout());
        
        // Header
        JLabel headerLabel = new JLabel("Supermarket Products", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(headerLabel, BorderLayout.NORTH);
        
        // Main content area
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(600); // Adjusted for no images
        
        // Products panel
        productsPanel = new JPanel(new GridLayout(0, 3, 10, 10));
        productsPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JScrollPane productsScrollPane = new JScrollPane(productsPanel);
        splitPane.setLeftComponent(productsScrollPane);
        
        // Cart panel
        JPanel cartPanel = new JPanel(new BorderLayout());
        cartPanel.setBorder(BorderFactory.createTitledBorder("Shopping Cart"));
        
        cartArea = new JTextArea(20, 25);
        cartArea.setEditable(false);
        cartArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        cartArea.setText("Cart is empty\n");
        
        totalLabel = new JLabel("Total: ₹0.00");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton checkoutButton = new JButton("Proceed to Checkout");
        JButton clearCartButton = new JButton("Clear Cart");
        
        checkoutButton.setFont(new Font("Arial", Font.BOLD, 14));
        clearCartButton.setFont(new Font("Arial", Font.PLAIN, 14));
        
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        buttonPanel.add(checkoutButton);
        buttonPanel.add(clearCartButton);
        
        cartPanel.add(totalLabel, BorderLayout.NORTH);
        cartPanel.add(new JScrollPane(cartArea), BorderLayout.CENTER);
        cartPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        splitPane.setRightComponent(cartPanel);
        add(splitPane, BorderLayout.CENTER);
        
        // Load products
        loadProductCards();
        
        // Button actions
        checkoutButton.addActionListener(e -> proceedToCheckout());
        clearCartButton.addActionListener(e -> clearCart());
    }
    
    private void loadProductCards() {
        for (Product product : products) {
            JPanel productCard = createProductCard(product);
            productsPanel.add(productCard);
        }
        productsPanel.revalidate();
    }
    
    private JPanel createProductCard(Product product) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        card.setBackground(Color.WHITE);
        card.setPreferredSize(new Dimension(180, 120));
        
        // Product name and price only - NO IMAGE
        JLabel nameLabel = new JLabel(product.getName(), JLabel.CENTER);
        JLabel priceLabel = new JLabel(String.format("₹%.2f", product.getPrice()), JLabel.CENTER);
        
        nameLabel.setFont(new Font("Arial", Font.BOLD, 16));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 18));
        priceLabel.setForeground(Color.BLUE);
        
        // Add to cart button
        JButton addButton = new JButton("Add to Cart");
        addButton.setFont(new Font("Arial", Font.PLAIN, 14));
        addButton.setBackground(new Color(50, 150, 50)); // Green color
        addButton.setForeground(Color.WHITE);
        
        // Layout without image
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        infoPanel.add(nameLabel);
        infoPanel.add(priceLabel);
        
        // REMOVED: card.add(imageLabel, BorderLayout.CENTER);
        card.add(infoPanel, BorderLayout.CENTER);
        card.add(addButton, BorderLayout.SOUTH);
        
        // Add button action
        addButton.addActionListener(e -> addToCart(product));
        
        return card;
    }
    
    private void addToCart(Product product) {
        // Check if product already in cart
        for (CartItem item : cart) {
            if (item.getProduct().getId() == product.getId()) {
                item.setQuantity(item.getQuantity() + 1);
                updateCartDisplay();
                return;
            }
        }
        
        // Add new item to cart
        cart.add(new CartItem(product, 1));
        updateCartDisplay();
    }
    
    private void updateCartDisplay() {
        StringBuilder cartText = new StringBuilder();
        double total = 0;
        
        if (cart.isEmpty()) {
            cartText.append("Cart is empty\n");
        } else {
            cartText.append("Your Cart:\n\n");
            for (CartItem item : cart) {
                cartText.append(String.format("%-15s x%-3d ₹%7.2f\n", 
                    item.getProduct().getName(), 
                    item.getQuantity(), 
                    item.getTotalPrice()));
                total += item.getTotalPrice();
            }
            cartText.append("\n" + "=".repeat(30) + "\n");
        }
        
        cartArea.setText(cartText.toString());
        totalLabel.setText(String.format("Total: ₹%.2f", total));
    }
    
    private void clearCart() {
        cart.clear();
        updateCartDisplay();
    }
    
    private void proceedToCheckout() {
        if (cart.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Your cart is empty!");
            return;
        }
        
        new CheckoutPage(cart, this).setVisible(true);
    }
}
