Supermarket Billing System -

A comprehensive desktop application built with Java Swing to automate supermarket billing operations.
Streamlines product selection, cart management, tax calculations (8%), and receipt printing for efficient retail workflows.
No external database required—in-memory storage with 15 hardcoded products like Milk, Bread, and Eggs.
​

Features
User Authentication: Secure login (admin credentials hardcoded).

Product Catalog: Browse 15 items with real-time pricing.

Shopping Cart: Add items, update quantities, view running total.

Billing & Tax: Automatic 8% tax computation and final total.

Receipt Generation: Professional printable invoices with date/timestamp.

User-Friendly GUI: Intuitive Swing interface with clean layout and error handling.
​

Tech Stack
Java JDK 8+ (core OOP, event handling, data structures).
Java Swing (GUI components: JFrame, JPanel, JButton, JTextArea).
NetBeans IDE (recommended for development).
In-memory storage (ArrayList<Product>, no external DB).
​

System Requirements
Java Runtime Environment (JRE) 8 or higher.
IDE: NetBeans (optional, for editing).
No additional dependencies—pure Java.
​

Quick Start
Clone the repository
Open in NetBeans or any Java IDE.
Run the main class: BillingSystem.java.
Login with username: admin, password: admin.
Start shopping!
​

Project Structure
text
src/
├── com/mycompany/billingsystem/
│   ├── BillingSystem.java      # Main entry point
│   ├── DatabaseHelper.java     # In-memory data & auth
│   ├── Product.java            # Product model
│   ├── CartItem.java           # Cart model
│   ├── LoginPage.java          # Login GUI
│   ├── HomePage.java           # Product catalog & cart
│   └── CheckoutPage.java       # Receipt generation
Key classes implement MVC-like separation: models (Product/CartItem), helpers (DatabaseHelper), and views (LoginPage/HomePage/CheckoutPage).
​
​

Usage Demo
Login → Enter credentials.
Username : admin
Password: password

Browse Products → Click "Add to Cart" on items.

Manage Cart → Adjust quantities, view total.

Checkout → Generate and print receipt (e.g., Milk x2: subtotal, tax, total).
​

Class Diagram
text
BillingSystem (Main)
├── LoginPage
├── HomePage
│   └── CheckoutPage
├── DatabaseHelper
├── Product
└── CartItem
Visual from project report shows clear relationships.
​

Future Enhancements
Integrate MySQL/PostgreSQL for persistent storage.
Add barcode scanner and inventory alerts.
Support multiple payments (UPI/Card).
Generate sales reports (daily/weekly).
Admin panel for product/user management.
​

Contributing
Fork the repo, create a feature branch, and submit a PR. Follow Java naming conventions and test thoroughly.

License
MIT License - feel free to use and modify.
