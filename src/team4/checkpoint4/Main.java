package team4.checkpoint4;//Team 4
//This program creates a simple menu based for our cookie shop displaying and being
//able to manage Customer/Cookie data and looking at delivery orders.
// Reports are here but they haven't been implemented yet.


class Customer {
    private int customerID;
    private String firstName;
    private String lastName;
    private String phone;


    public Customer(int customerID, String firstName, String lastName, String phone) {
        this.customerID = customerID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }


    public int getCustomerID() {
        return customerID;
    }


    public String getFirstName() {
        return firstName;
    }


    public String getLastName() {
        return lastName;
    }


    public String getPhone() {
        return phone;
    }


    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }


    public void setLastName(String lastName) {
        this.lastName = lastName;
    }


    public void setPhone(String phone) {
        this.phone = phone;
    }


    public String toString() {
        return "Customer ID: " + customerID + " | Name: " + firstName + " " + lastName + " | Phone: " + phone;
    }
}


class Cookie {
    private int cookieID;
    private String flavor;
    private double price;
    private String status; // Available or Unavailable


    public Cookie(int cookieID, String flavor, double price, String status) {
        this.cookieID = cookieID;
        this.flavor = flavor;
        this.price = price;
        setStatus(status);
    }


    public int getCookieID() {
        return cookieID;
    }


    public String getFlavor() {
        return flavor;
    }


    public double getPrice() {
        return price;
    }


    public String getStatus() {
        return status;
    }


    public void setFlavor(String flavor) {
        this.flavor = flavor;
    }


    public void setPrice(double price) {
        this.price = price;
    }


    public void setStatus(String status) {
        if (status.equalsIgnoreCase("Available")) {
            this.status = "Available";
        } else {
            this.status = "Unavailable";
        }
    }


    public String toString() {
        return "Cookie ID: " + cookieID + " | Flavor: " + flavor + " | Price: $" + price + " | Status: " + status;
    }
}


class Order {
    private int orderID;
    private int customerID;
    private int cookieID;
    private int quantity;
    private String orderType; // instore pickup delivery


    public Order(int orderID, int customerID, int cookieID, int quantity, String orderType) {
        this.orderID = orderID;
        this.customerID = customerID;
        this.cookieID = cookieID;
        this.quantity = quantity;
        this.orderType = orderType;
    }


    public String toString() {
        return "Order ID: " + orderID + " | Customer ID: " + customerID + " | Cookie ID: "
                + cookieID + " | Quantity: " + quantity + " | Type: " + orderType;
    }
}


