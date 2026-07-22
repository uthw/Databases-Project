package team4.checkpoint4.functions;

import team4.checkpoint4.sql.SQLUtils;

import java.util.Scanner;

public class CustomerFunctions {
    public static void addCustomer(Scanner sc) {
        System.out.print("Enter customer ID: ");
        int customerId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();
        System.out.print("Enter last name: ");
        String lastName = sc.nextLine();
        System.out.print("Enter phone number: ");
        String phoneNumber = sc.nextLine();
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        System.out.print("Enter preferred communication method: ");
        String commMethod = sc.nextLine();
        System.out.print("Enter street address: ");
        String streetAddress = sc.nextLine();
        System.out.print("Enter city: ");
        String city = sc.nextLine();
        System.out.print("Enter state: ");
        String state = sc.nextLine();
        System.out.print("Enter zip code: ");
        String zipCode = sc.nextLine();

        String sql = "INSERT INTO CUSTOMER (CustomerID, FirstName, LastName, PhoneNum, Username, Password, CommMethod, StreetAddress, City, State, Zipcode) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        SQLUtils.updateDb(sql, customerId, firstName, lastName, phoneNumber, username, password, commMethod, streetAddress, city, state, zipCode);

        System.out.println("Add completed");
    }

    public static void editCustomer(Scanner sc) {
        String[] columns = {"FirstName", "LastName", "PhoneNum", "Username", "Password", "CommMethod", "StreetAddress", "City", "State", "Zipcode"};
        SQLUtils.editTable(sc, "CUSTOMER", "CustomerID", columns);
    }

    public static void deleteCustomer(Scanner sc) {
        SQLUtils.deleteRowFromTable(sc, "CUSTOMER", "CustomerID");
    }

    public static void searchCustomers(Scanner sc) {
        String[] columns = {"FirstName", "LastName", "Username"}; // More columns could be added to this as needed
        SQLUtils.searchTable(sc, "CUSTOMER", columns);
    }
}
