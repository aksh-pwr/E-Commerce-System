package Main;

import java.util.*;
import Products.*;   // product, ElectronicsProduct, ClothingProduct, BookProduct
import cart.*;
import orders.*;

public class ECommerceSystem {

    static Scanner sc = new Scanner(System.in);
    static ShoppingCart cart = new ShoppingCart();
    static List<product> products = new ArrayList<>();

    public static void main(String[] args) {

        products.add(new ElectronicsProduct(
                "E001", "Smartphone X", 50000,
                "Latest smartphone with 5G", 50,
                "TechBrand", 24));

        products.add(new ClothingProduct(
                "C001", "Cotton T-Shirt", 1200,
                "100% Cotton T-Shirt", 100,
                "M", "Blue", "Cotton"));

        products.add(new BookProduct(
                "B001", "Java Programming", 800,
                "Learn Java from scratch", 75,
                "John Doe", "978-3-16-148410-0", 400));

        while (true) {
            System.out.println("\n=== E-COMMERCE SYSTEM ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> products.forEach(product::displayDetails);
                case 2 -> addToCart();
                case 3 -> cart.displayCart();
                case 4 -> new Order(cart).printOrder();
                case 5 -> System.out.println("Exiting....");
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static void addToCart() {
        System.out.print("Enter Product ID: ");
        String id = sc.next();
        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        for (product p : products) {
            if (p.getId().equalsIgnoreCase(id) && p.getStock() >= qty) {
                cart.addItem(p, qty);
                System.out.println(p.getName() + " added to cart!");
                return;
            }
        }
        System.out.println("Product not available");
    }
}
