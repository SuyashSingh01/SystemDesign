package EcommerceSystemDesign;

import EcommerceSystemDesign.Inventory.CartItem;
import EcommerceSystemDesign.Inventory.CartPriceCalculator;
import EcommerceSystemDesign.Inventory.Product;
import EcommerceSystemDesign.Inventory.ShoppingCart;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello There's ! \nThis Side Suyash Singh");

        Product ketchup = new Product(1, 10, "ketchup");
        Product bread = new Product(2, 40, "bread");

        ShoppingCart cart = new ShoppingCart();
        cart.addItem(ketchup, 2);
        cart.addItem(bread);
        cart.addItem(new Product(1, 10, "ketchup")); // same id -> merges into the ketchup line (qty 3)

        for (CartItem item : cart.getItems()) {
            System.out.println(item.getProduct().getName() + " x " + item.getQuantity());
        }

        CartPriceCalculator calculator = new CartPriceCalculator();
        System.out.println("Subtotal: " + calculator.calculateSubtotal(cart));
    }
}
