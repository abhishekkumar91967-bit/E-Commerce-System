import java.util.ArrayList;

public class OrderManager {

    private ArrayList<Order> orders;

    public OrderManager() {

        orders = new ArrayList<>();
    }

    public void placeOrder(ShoppingCart cart) {

        if (cart.getItems().isEmpty()) {

            System.out.println("\nCart is empty.");
            return;
        }

        Order order = new Order(cart);

        orders.add(order);

        order.displayOrder();

        cart.clearCart();
    }

    public void viewOrders() {

        System.out.println("\n============= ORDER HISTORY =============");

        if (orders.isEmpty()) {

            System.out.println("No Orders Found.");
            return;
        }

        for (Order order : orders) {

            System.out.println("--------------------------------");
            System.out.println("Order ID : " + order.getOrderId());
            System.out.printf("Amount   : ₹%.2f%n",
                    order.getFinalAmount());
        }

        System.out.println("--------------------------------");
    }

    public int getOrderCount() {

        return orders.size();
    }

}