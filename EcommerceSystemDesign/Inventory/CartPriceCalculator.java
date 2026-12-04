package EcommerceSystemDesign.Inventory;

/**
 * Single Responsibility: work out how much a cart costs.
 * Pricing rules (discounts, tax) change for different reasons than cart contents,
 * so they live here and not in ShoppingCart.
 */
public class CartPriceCalculator {

    public double calculateSubtotal(ShoppingCart cart) {
        double subtotal = 0;
        for (CartItem item : cart.getItems()) {
            subtotal += item.getProduct().getPrice() * item.getQuantity();
        }
        return subtotal;
    }
}
