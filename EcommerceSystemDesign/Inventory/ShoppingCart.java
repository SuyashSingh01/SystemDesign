package EcommerceSystemDesign.Inventory;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Single Responsibility: track WHAT is in the cart and HOW MANY of each.
 * It does not calculate prices (see CartPriceCalculator) and does not print anything.
 */
public class ShoppingCart {
    // productId -> cart line. LinkedHashMap keeps items in the order they were added.
    private final Map<Integer, CartItem> items = new LinkedHashMap<>();

    public void addItem(Product product) {
        addItem(product, 1);
    }

    // Adding a product that is already in the cart increases its quantity
    // instead of creating a duplicate line.
    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive: " + quantity);
        }
        CartItem existing = items.get(product.getId());
        if (existing == null) {
            items.put(product.getId(), new CartItem(product, quantity));
        } else {
            existing.setQuantity(existing.getQuantity() + quantity);
        }
    }

    // Setting quantity to 0 removes the product from the cart.
    public void updateQuantity(int productId, int quantity) {
        CartItem item = items.get(productId);
        if (item == null) {
            throw new IllegalArgumentException("Product " + productId + " is not in the cart");
        }
        if (quantity == 0) {
            items.remove(productId);
        } else {
            item.setQuantity(quantity);
        }
    }

    public boolean removeItem(int productId) {
        return items.remove(productId) != null;
    }

    public List<CartItem> getItems() {
        return List.copyOf(items.values()); // unmodifiable snapshot
    }

    public int getTotalQuantity() {
        int total = 0;
        for (CartItem item : items.values()) {
            total += item.getQuantity();
        }
        return total;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public void clear() {
        items.clear();
    }
}
