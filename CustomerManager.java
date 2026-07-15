import java.util.ArrayList;

public class CustomerManager {

    private ArrayList<Customer> customers;

    public CustomerManager() {

        customers = new ArrayList<>();
    }

    // Add Customer

    public void addCustomer(Customer customer) {

        customers.add(customer);

        System.out.println("Customer added successfully.");
    }

    // View Customers

    public void viewCustomers() {

        if (customers.isEmpty()) {

            System.out.println("\nNo Customers Found.");

            return;
        }

        System.out.println("\n============= CUSTOMER LIST =============");

        for (Customer customer : customers) {

            customer.displayCustomer();
        }
    }

    // Search Customer

    public Customer searchCustomer(String customerId) {

        for (Customer customer : customers) {

            if (customer.getCustomerId().equalsIgnoreCase(customerId)) {

                return customer;
            }
        }

        return null;
    }

    // Update Customer

    public void updateCustomer(String customerId,
                               String name,
                               String email,
                               String phone,
                               String address) {

        Customer customer = searchCustomer(customerId);

        if (customer == null) {

            System.out.println("Customer Not Found.");

            return;
        }

        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);

        System.out.println("Customer Updated Successfully.");
    }

    // Delete Customer

    public void deleteCustomer(String customerId) {

        Customer customer = searchCustomer(customerId);

        if (customer == null) {

            System.out.println("Customer Not Found.");

            return;
        }

        customers.remove(customer);

        System.out.println("Customer Deleted Successfully.");
    }

    public ArrayList<Customer> getCustomers() {

        return customers;
    }

}