package team4.checkpoint4;

import java.util.ArrayList;
import java.util.Scanner;

import team4.checkpoint4.functions.Reports;

public class CookieCompanySystem_Simple {


    static ArrayList<Customer> customers = new ArrayList<Customer>();
    static ArrayList<Cookie> cookies = new ArrayList<Cookie>();
    static ArrayList<Order> orders = new ArrayList<Order>();


    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {
        CookieShop.conn = CookieShop.initializeDb();
        if (CookieShop.conn == null) {
            System.out.println("Database connetion failed");
        }
        addDummyData();


        int choice = -1;


        while (choice != 0) {
            printMenu();
            System.out.print("Enter a menu choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            //different cases for the menu
            switch (choice) {
                case 1:
                    addCustomer();
                    break;
                case 2:
                    addCookie();
                    break;
                case 3:
                    editCustomer();
                    break;
                case 4:
                    editCookie();
                    break;
                case 5:
                    deleteCustomer();
                    break;
                case 6:
                    deleteCookie();
                    break;
                case 7:
                    searchCustomer();
                    break;
                case 8:
                    searchCookie();
                    break;
                case 9:
                    placeOrder();
                    break;
                case 10:
                    pickupOrder();
                    break;
                case 11:
                    deliveryOrder();
                    break;
                case 12:
                    reports();
                    break;
                case 13:
                    listAllData();
                    break;
                case 0:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Invalid");
                    break;
            }
        }
    }


    public static void printMenu() {
        System.out.println("\nCOOKIE COMPANY MENU");
        System.out.println("1. Add Customer");
        System.out.println("2. Add Cookie");
        System.out.println("3. Edit Customer");
        System.out.println("4. Edit Cookie");
        System.out.println("5. Delete Customer");
        System.out.println("6. Delete Cookie");
        System.out.println("7. Search Customer");
        System.out.println("8. Search Cookie");
        System.out.println("9. Place Order");
        System.out.println("10. Pickup Order");
        System.out.println("11. Delivery Order");
        System.out.println("12. Reports");
        System.out.println("13. List All Data");
        System.out.println("0. Exit");
    }


    public static void addDummyData() {


        // dummy customer data
        customers.add(new Customer(1, "Alice", "Brown", "555-1111"));
        customers.add(new Customer(2, "Bob", "Smith", "555-2222"));
        customers.add(new Customer(3, "Charlie", "Johnson", "555-3333"));
        customers.add(new Customer(4, "David", "Wilson", "555-4444"));
        customers.add(new Customer(5, "Emma", "Davis", "555-5555"));
        customers.add(new Customer(6, "Frank", "Miller", "555-6666"));
        customers.add(new Customer(7, "Grace", "Taylor", "555-7777"));
        customers.add(new Customer(8, "Henry", "Moore", "555-8888"));
        customers.add(new Customer(9, "Isabella", "Thomas", "555-9999"));
        customers.add(new Customer(10, "Jack", "Anderson", "555-0000"));
        //dummy cookie data
        cookies.add(new Cookie(1, "Chocolate Chip", 2.50, "Available"));
        cookies.add(new Cookie(2, "Sugar Cookie", 2.00, "Available"));
        cookies.add(new Cookie(3, "Peanut Butter", 2.75, "Unavailable"));
        cookies.add(new Cookie(4, "Oatmeal Raisin", 2.25, "Available"));
        cookies.add(new Cookie(5, "Snickerdoodle", 2.50, "Available"));
        cookies.add(new Cookie(6, "Double Chocolate", 3.00, "Available"));
        cookies.add(new Cookie(7, "White Chocolate Macadamia", 3.25, "Available"));
        cookies.add(new Cookie(8, "M&M Cookie", 2.75, "Unavailable"));
        cookies.add(new Cookie(9, "Lemon Cookie", 2.50, "Available"));
        cookies.add(new Cookie(10, "Red Velvet", 3.25, "Available"));
    }


    public static void addCustomer() {
        int id = customers.size() + 1;


        System.out.print("First name: ");
        String firstName = scanner.nextLine();


        System.out.print("Last name: ");
        String lastName = scanner.nextLine();


        System.out.print("Phone: ");
        String phone = scanner.nextLine();


        customers.add(new Customer(id, firstName, lastName, phone));
        System.out.println("Customer added");
    }


    public static void addCookie() {
        int id = cookies.size() + 1;


        System.out.print("Flavor: ");
        String flavor = scanner.nextLine();


        System.out.print("Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();


        System.out.print("Status (Available/Unavailable): ");
        String status = scanner.nextLine();


        cookies.add(new Cookie(id, flavor, price, status));
        System.out.println("Cookie added");
    }


    public static void editCustomer() {
        System.out.print("Enter customer ID to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Customer c = findCustomer(id);


        if (c == null) {
            System.out.println("Customer not found");
            return;
        }


        System.out.print("New first name: ");
        c.setFirstName(scanner.nextLine());


        System.out.print("New last name: ");
        c.setLastName(scanner.nextLine());


        System.out.print("New phone: ");
        c.setPhone(scanner.nextLine());


        System.out.println("Customer updated");
    }


    public static void editCookie() {
        System.out.print("Enter cookie ID to edit: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Cookie c = findCookie(id);


        if (c == null) {
            System.out.println("Cookie not found");
            return;
        }


        System.out.print("New flavor: ");
        c.setFlavor(scanner.nextLine());


        System.out.print("New price: ");
        c.setPrice(scanner.nextDouble());
        scanner.nextLine();


        System.out.print("New status (Available/Unavailable): ");
        c.setStatus(scanner.nextLine());


        System.out.println("Cookie updated");
    }


    public static void deleteCustomer() {
        System.out.print("Enter customer ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Customer c = findCustomer(id);


        if (c == null) {
            System.out.println("Customer not found");
        } else {
            customers.remove(c);
            System.out.println("Customer deleted");
        }
    }


    public static void deleteCookie() {
        System.out.print("Enter cookie ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Cookie c = findCookie(id);


        if (c == null) {
            System.out.println("Cookie not found.");
        } else {
            cookies.remove(c);
            System.out.println("Cookie deleted");
        }
    }


    public static void searchCustomer() {
        System.out.print("Enter customer ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Customer c = findCustomer(id);


        if (c == null) {
            System.out.println("Customer not found");
        } else {
            System.out.println(c);
        }
    }


    public static void searchCookie() {
        System.out.print("Enter cookie ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();


        Cookie c = findCookie(id);


        if (c == null) {
            System.out.println("Cookie not found");
        } else {
            System.out.println(c);
        }
    }


    public static void placeOrder() {
        System.out.print("Customer ID: ");
        int customerID = scanner.nextInt();


        System.out.print("Cookie ID: ");
        int cookieID = scanner.nextInt();


        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();


        int id = orders.size() + 1;
        orders.add(new Order(id, customerID, cookieID, quantity, "In Store"));


        System.out.println("Order completed.");
    }


    public static void pickupOrder() {
        System.out.print("Customer ID: ");
        int customerID = scanner.nextInt();


        System.out.print("Cookie ID: ");
        int cookieID = scanner.nextInt();


        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();


        int id = orders.size() + 1;
        orders.add(new Order(id, customerID, cookieID, quantity, "Pickup"));


        System.out.println("Pickup option completed.");
    }


    public static void deliveryOrder() {
        System.out.print("Customer ID: ");
        int customerID = scanner.nextInt();


        System.out.print("Cookie ID: ");
        int cookieID = scanner.nextInt();


        System.out.print("Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();


        System.out.print("Delivery address: ");
        String address = scanner.nextLine();


        int id = orders.size() + 1;
        orders.add(new Order(id, customerID, cookieID, quantity, "Delivery to " + address));


        System.out.println("Delivery option completed.");
    }

    public static void reports() {
        int choice = -1;

        while (choice != 0) {
            System.out.println("\nREPORTS MENU");
            System.out.println("1. Total items purchased by each customer");
            System.out.println("2. Most popular cookie");
            System.out.println("3. Most frequently used supplier");
            System.out.println("4. Customer with the most orders");
            System.out.println("5. Filter cookies by flavor and date");
            System.out.println("0. Return to Main Menu");
            System.out.print("Enter a report choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Reports.totalItemsPurchasedByCustomer();
                    break;

                case 2:
                    Reports.mostPopularCookie();
                    break;

                case 3:
                    Reports.mostUsedSupplier();
                    break;

                case 4:
                    Reports.customerWithMostOrders();
                    break;

                case 5:
                    Reports.filterCookiesByFlavorAndDate(scanner);
                    break;

                case 0:
                    System.out.println("Returning to main menu.");
                    break;

                default:
                    System.out.println("Invalid report choice.");
                    break;
            }
        }
    }



    public static void listAllData() {
        System.out.println("\nCUSTOMERS");
        for (Customer c : customers) {
            System.out.println(c);
        }


        System.out.println("\nCOOKIES");
        for (Cookie c : cookies) {
            System.out.println(c);
        }


        System.out.println("\nORDERS");
        for (Order o : orders) {
            System.out.println(o);
        }
    }


    public static Customer findCustomer(int id) {
        for (Customer c : customers) {
            if (c.getCustomerID() == id) {
                return c;
            }
        }
        return null;
    }


    public static Cookie findCookie(int id) {
        for (Cookie c : cookies) {
            if (c.getCookieID() == id) {
                return c;
            }
        }
        return null;
    }
}
