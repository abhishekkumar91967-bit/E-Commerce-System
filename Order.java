import java.util.Date;

public class Order {

    private static int orderCounter = 1000;

    private String orderId;
    private Date orderDate;
    private ShoppingCart cart;
    private double subtotal;
    private double gst;
    private double finalAmount;

    public Order(ShoppingCart cart) {

        this.orderId = "ORD" + orderCounter++;
        this.orderDate = new Date();
        this.cart = cart;

        this.subtotal = cart.getTotalAmount();
        this.gst = subtotal * 0.18;
        this.finalAmount = subtotal + gst;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public void displayOrder() {

        System.out.println("\n======================================");
        System.out.println("            ORDER DETAILS");
        System.out.println("======================================");

        System.out.println("Order ID : " + orderId);
        System.out.println("Date     : " + orderDate);

        cart.displayCart();

        System.out.println("--------------------------------------");
        System.out.printf("Subtotal      : ₹%.2f%n", subtotal);
        System.out.printf("GST (18%%)     : ₹%.2f%n", gst);
        System.out.printf("Final Amount  : ₹%.2f%n", finalAmount);

        System.out.println("--------------------------------------");
        System.out.println("Order Status : Processing");
        System.out.println("Thank you for shopping!");
    }

}