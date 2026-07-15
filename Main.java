
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static ArrayList<Product> products = new ArrayList<>();
    private static ShoppingCart cart = new ShoppingCart();
    private static CustomerManager customerManager = new CustomerManager();
    private static OrderManager orderManager = new OrderManager();

    private static void loadProducts() {

        products.add(new ElectronicsProduct(
                "E101",
                "Dell Laptop",
                65000,
                "Core i5 16GB RAM",
                10,
                "Dell",
                24));

        products.add(new ElectronicsProduct(
                "E102",
                "Samsung Galaxy S24",
                70000,
                "Android Smartphone",
                15,
                "Samsung",
                12));

        products.add(new ClothingProduct(
                "C101",
                "T-Shirt",
                999,
                "Premium Cotton T-Shirt",
                40,
                "L",
                "Black",
                "Cotton"));

        products.add(new ClothingProduct(
                "C102",
                "Jeans",
                1999,
                "Slim Fit Jeans",
                30,
                "32",
                "Blue",
                "Denim"));

        products.add(new BookProduct(
                "B101",
                "Java Programming",
                799,
                "Complete Java Guide",
                25,
                "Herbert Schildt",
                "9789355423480",
                950));

        products.add(new BookProduct(
                "B102",
                "Clean Code",
                899,
                "Software Engineering",
                20,
                "Robert C. Martin",
                "9780132350884",
                464));
    }

    public static void main(String[] args) {

        loadProducts();

        boolean exit = false;

        while (!exit) {

            System.out.println("\n========================================");
            System.out.println("      E-COMMERCE MANAGEMENT SYSTEM");
            System.out.println("========================================");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Update Cart");
            System.out.println("5. Remove from Cart");
            System.out.println("6. Customer Management");
            System.out.println("7. Checkout");
            System.out.println("8. Order History");
            System.out.println("9. Exit");
            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart();
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    updateCart();
                    break;

                case 5:
                    removeFromCart();
                    break;

                case 6:
                    customerMenu();
                    break;

                case 7:
                    checkout();
                    break;

                case 8:
                    orderManager.viewOrders();
                    break;

                case 9:
                    exit = true;
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }

    private static void viewProducts() {

        System.out.println("\n============= PRODUCT LIST =============");

        for (Product product : products) {
            product.displayInfo();
        }
    }

    private static Product searchProduct(String id) {

        for (Product product : products) {

            if (product.getId().equalsIgnoreCase(id)) {
                return product;
            }
        }

        return null;
    }

    private static void addToCart() {

        viewProducts();

        System.out.print("\nEnter Product ID : ");
        String id = scanner.nextLine();

        Product product = searchProduct(id);

        if (product == null) {

            System.out.println("Product Not Found.");
            return;
        }

        System.out.print("Enter Quantity : ");
        int quantity = Integer.parseInt(scanner.nextLine());

        if (quantity <= 0) {

            System.out.println("Invalid Quantity.");
            return;
        }

        if (quantity > product.getStockQuantity()) {

            System.out.println("Insufficient Stock.");
            return;
        }

        cart.addItem(product, quantity);
    }



    private static void updateCart() {

        if (cart.getItems().isEmpty()) {

            System.out.println("Cart is Empty.");
            return;
        }

        cart.displayCart();

        System.out.print("\nEnter Product ID : ");
        String productId = scanner.nextLine();

        Product product = searchProduct(productId);

        if (product == null) {

            System.out.println("Product Not Found.");
            return;
        }

        System.out.print("Enter New Quantity : ");
        int quantity = Integer.parseInt(scanner.nextLine());

        if (quantity <= 0) {

            System.out.println("Invalid Quantity.");
            return;
        }

        if (quantity > product.getStockQuantity()) {

            System.out.println("Insufficient Stock.");
            return;
        }

        cart.updateQuantity(productId, quantity);
    };

    private static void removeFromCart() {

        if (cart.getItems().isEmpty()) {

            System.out.println("Cart is Empty.");
            return;
        }

        cart.displayCart();

        System.out.print("\nEnter Product ID : ");
        String productId = scanner.nextLine();

        cart.removeItem(productId);
    }

    private static void customerMenu() {

        while (true) {

            System.out.println("\n========== CUSTOMER MANAGEMENT ==========");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Search Customer");
            System.out.println("4. Update Customer");
            System.out.println("5. Delete Customer");
            System.out.println("6. Back");
            System.out.print("Enter Choice : ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Customer ID : ");
                    String id = scanner.nextLine();

                    System.out.print("Name : ");
                    String name = scanner.nextLine();

                    System.out.print("Email : ");
                    String email = scanner.nextLine();

                    System.out.print("Phone : ");
                    String phone = scanner.nextLine();

                    System.out.print("Address : ");
                    String address = scanner.nextLine();

                    customerManager.addCustomer(
                            new Customer(
                                    id,
                                    name,
                                    email,
                                    phone,
                                    address));

                    break;

                case 2:

                    customerManager.viewCustomers();
                    break;

                case 3:

                    System.out.print("Enter Customer ID : ");
                    String searchId = scanner.nextLine();

                    Customer customer =
                            customerManager.searchCustomer(searchId);

                    if (customer != null) {

                        customer.displayCustomer();

                    } else {

                        System.out.println("Customer Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Customer ID : ");
                    String updateId = scanner.nextLine();

                    System.out.print("New Name : ");
                    String newName = scanner.nextLine();

                    System.out.print("New Email : ");
                    String newEmail = scanner.nextLine();

                    System.out.print("New Phone : ");
                    String newPhone = scanner.nextLine();

                    System.out.print("New Address : ");
                    String newAddress = scanner.nextLine();

                    customerManager.updateCustomer(
                            updateId,
                            newName,
                            newEmail,
                            newPhone,
                            newAddress);

                    break;

                case 5:

                    System.out.print("Customer ID : ");
                    String deleteId = scanner.nextLine();

                    customerManager.deleteCustomer(deleteId);

                    break;

                case 6:

                    return;

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }



    private static void checkout() {

        if (cart.getItems().isEmpty()) {

            System.out.println("\nCart is Empty.");
            return;
        }

        orderManager.placeOrder(cart);

        System.out.println("\nOrder Placed Successfully.");
    };

}