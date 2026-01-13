package cart;

import Products.product;

public class CartItem {
    public product product;
    public int quantity;

    public CartItem(product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getFinalPrice() * quantity;
    }
}

