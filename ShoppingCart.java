

import java.util.ArrayList;
import java.util.List;



public class ShoppingCart {

    private ArrayList<CartItem> items;

    public ShoppingCart() {

        items = new ArrayList<>();
    }

    // Add Product

    public void addItem(Product product, int quantity) {

        for (CartItem item : items) {

            if (item.getProduct().getId().equals(product.getId())) {

                item.setQuantity(item.getQuantity() + quantity);

                System.out.println(product.getName() + " quantity updated.");

                return;
            }
        }

        items.add(new CartItem(product, quantity));

        System.out.println(product.getName() + " added to cart.");
    }

    // Remove Product

    public void removeItem(String productId) {

        boolean removed = items.removeIf(

                item -> item.getProduct().getId().equals(productId));

        if (removed)

            System.out.println("Product removed successfully.");

        else

            System.out.println("Product not found.");
    }

    // Update Quantity

    public void updateQuantity(String productId, int quantity) {

        for (CartItem item : items) {

            if (item.getProduct().getId().equals(productId)) {

                item.setQuantity(quantity);

                System.out.println("Quantity Updated.");

                return;
            }
        }

        System.out.println("Product not found.");
    }

    // Calculate Total

    public double getTotalAmount() {

        double total = 0;

        for (CartItem item : items) {

            total += item.getItemTotal();
        }

        return total;
    }

    // Display Cart

    public void displayCart() {

        System.out.println("\n================ SHOPPING CART ================");

        if (items.isEmpty()) {

            System.out.println("Cart is Empty.");

            return;
        }

        System.out.printf("%-10s %-25s %-12s %-10s %-12s%n",

                "ID",

                "Product",

                "Price",

                "Qty",

                "Total");

        System.out.println("---------------------------------------------------------------");

        for (CartItem item : items) {

            item.displayItem();
        }

        System.out.println("---------------------------------------------------------------");

        System.out.printf("Cart Total : ₹%.2f%n", getTotalAmount());

    }

    public List<CartItem> getItems() {

        return items;
    }

    public void clearCart() {

        items.clear();
    }

}
