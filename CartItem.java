

public class CartItem {

    private Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {

        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() {

        return product;
    }

    public int getQuantity() {

        return quantity;
    }

    public void setQuantity(int quantity) {

        this.quantity = quantity;
    }

    public double getItemTotal() {

        return product.getFinalPrice() * quantity;
    }

    public void displayItem() {

        System.out.printf("%-10s %-25s ₹%-10.2f %-8d ₹%-10.2f%n",

                product.getId(),

                product.getName(),

                product.getFinalPrice(),

                quantity,

                getItemTotal());
    }

}
