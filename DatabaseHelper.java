import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper {
    private static List<Product> products = new ArrayList<>();
    
    public static void initializeDatabase() {
        System.out.println("Initializing application with hardcoded data...");
        
        // Create hardcoded products list 
        products.clear();
        products.add(new Product(1, "Milk", 160));
        products.add(new Product(2, "Bread", 60));
        products.add(new Product(3, "Eggs", 100));
        products.add(new Product(4, "Ketchup", 250));
        products.add(new Product(5, "Butter", 100));
        products.add(new Product(6, "Cheese", 114));
        products.add(new Product(7, "Yogurt", 60));
        products.add(new Product(8, "Apple", 15));
        products.add(new Product(9, "Banana", 12));
        products.add(new Product(10, "Orange", 50));
        products.add(new Product(11, "Potato", 30));
        products.add(new Product(12, "Tomato", 45));
        products.add(new Product(13, "Chicken", 400));
        products.add(new Product(14, "Rice", 200));
        products.add(new Product(15, "Pasta", 250));
        
        System.out.println("15 products loaded successfully");
    }
    
    public static boolean validateUser(String username, String password) {
        // Simple hardcoded validation - no database needed
        System.out.println("Validating user: " + username);
        
        // Trim spaces and check against hardcoded credentials
        if (username != null && password != null) {
            boolean isValid = "admin".equals(username.trim()) && "password".equals(password.trim());
            System.out.println("Login result: " + isValid);
            return isValid;
        }
        return false;
    }
    
    public static List<Product> getAllProducts() {
        return new ArrayList<>(products); // Return copy of the products list
    }
}
