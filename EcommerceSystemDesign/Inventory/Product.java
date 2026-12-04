package EcommerceSystemDesign.Inventory;

public class Product {
    private final int id;
    private final String name;
    private double price;

    public Product(int id, double price, String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        this.id = id;
        this.name = name;
        this.price = validatePrice(price);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = validatePrice(price);
    }

    private static double validatePrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative: " + price);
        }
        return price;
    }

    // Two Product objects are the same product if they have the same id.
    // Without this, equals() compares memory addresses, so list.remove(new Product(1, ...))
    // would never find the product you added earlier.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product other)) return false;
        return id == other.id;
    }

    // Rule: if you override equals(), you must override hashCode() too,
    // otherwise HashMap/HashSet will treat equal products as different keys.
    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return name + " (id=" + id + ", price=" + price + ")";
    }
}
