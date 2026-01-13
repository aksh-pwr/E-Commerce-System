package Products;

public abstract class product {

    protected String id;
    protected String name;
    protected double price;
    protected String description;
    protected int stock;

    public product(String id, String name, double price, String description, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
        this.stock = stock;
    }

    public abstract double calculateDiscount();
    public abstract void displayDetails();

    public double getFinalPrice() {
        return price - calculateDiscount();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getStock() { return stock; }

    public void reduceStock(int qty) {
        stock -= qty;
    }
}

