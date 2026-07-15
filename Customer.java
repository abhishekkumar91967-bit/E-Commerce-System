public class Customer {

    private String customerId;
    private String name;
    private String email;
    private String phone;
    private String address;

    public Customer(String customerId,
                    String name,
                    String email,
                    String phone,
                    String address) {

        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public String getCustomerId() {

        return customerId;
    }

    public String getName() {

        return name;
    }

    public String getEmail() {

        return email;
    }

    public String getPhone() {

        return phone;
    }

    public String getAddress() {

        return address;
    }

    public void setName(String name) {

        this.name = name;
    }

    public void setEmail(String email) {

        this.email = email;
    }

    public void setPhone(String phone) {

        this.phone = phone;
    }

    public void setAddress(String address) {

        this.address = address;
    }

    public void displayCustomer() {

        System.out.println("-----------------------------------------");
        System.out.println("Customer ID : " + customerId);
        System.out.println("Name        : " + name);
        System.out.println("Email       : " + email);
        System.out.println("Phone       : " + phone);
        System.out.println("Address     : " + address);
        System.out.println("-----------------------------------------");
    }

}