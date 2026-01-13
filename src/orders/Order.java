package orders;

import cart.ShoppingCart;
import java.util.Date;

public class Order {

    private static int counter = 1000;
    private String orderId;
    private Date orderDate;
    private ShoppingCart cart;

    public Order(ShoppingCart cart) {
        this.cart = cart;
        this.orderDate = new Date();
        this.orderId = "ORD" + counter++;
    }

    public void printOrder() {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);

        cart.displayCart();

        double subtotal = cart.getTotal();
        double gst = subtotal * 0.18;

        System.out.println("\nOrder Summary:");
        System.out.printf("Subtotal: ₹%.2f%n", subtotal);
        System.out.printf("GST (18%%): ₹%.2f%n", gst);
        System.out.printf("Final Amount: ₹%.2f%n", subtotal + gst);

        System.out.println("\n🎉 ORDER CONFIRMED!");
        System.out.println("Status: Processing");
        System.out.println("Estimated Delivery: 7 days");
    }
}

