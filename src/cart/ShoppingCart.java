package cart;

import java.util.*;
import Products.product;

public class ShoppingCart {

    private List<CartItem> items = new ArrayList<>();

    public void addItem(product product, int qty) {
        items.add(new CartItem(product, qty));
        product.reduceStock(qty);
    }

    public void displayCart() {
        System.out.println("\n=== SHOPPING CART ===");
        System.out.println("Product ID      Name                 Price      Qty        Total");
        System.out.println("----------------------------------------------------------------------");

        double total = 0;
        for (CartItem item : items) {
            System.out.printf("%-15s %-20s ₹%-10.2f %-10d ₹%.2f%n",
                    item.product.getId(),
                    item.product.getName(),
                    item.product.getFinalPrice(),
                    item.quantity,
                    item.getTotal());
            total += item.getTotal();
        }
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Total Amount: ₹%.2f%n", total);
    }

    public double getTotal() {
        return items.stream().mapToDouble(CartItem::getTotal).sum();
    }
}

