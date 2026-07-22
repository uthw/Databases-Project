package team4.checkpoint4.menu;

import team4.checkpoint4.functions.CustomerFunctions;
import team4.checkpoint4.functions.OrderFunctions;
import team4.checkpoint4.functions.Reports;

import java.util.Scanner;

public class CookieShopMenu {
    static Scanner scanner = new Scanner(System.in);

    public static void printMenu() {
        System.out.println("\nCOOKIE COMPANY MENU");
        System.out.println("1. Add Customer");
        System.out.println("2. Edit Customer");
        System.out.println("3. Delete Customer");
        System.out.println("4. Search Customers");
        System.out.println("5. Process Order");
        System.out.println("6. Update Order Status");
        System.out.println("7. View Completed Orders");
        System.out.println("8. View a Report");
        System.out.println("0. Exit");
    }

    public static void optionsLoop() {
        int choice;

        while (true) {
            printMenu();
            System.out.print("Enter a menu choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            //different cases for the menu
            switch (choice) {
                case 1:
                    CustomerFunctions.addCustomer(scanner);
                    break;
                case 2:
                    CustomerFunctions.editCustomer(scanner);
                    break;
                case 3:
                    CustomerFunctions.deleteCustomer(scanner);
                    break;
                case 4:
                    CustomerFunctions.searchCustomers(scanner);
                    break;
                case 5:
                    OrderFunctions.processNewOrder(scanner);
                    break;
                case 6:
                    OrderFunctions.completeOrder(scanner);
                    break;
                case 7:
                    OrderFunctions.getCompletedOrders(scanner);
                    break;
                case 8:
                    reports();
                    break;
                case 0:
                    System.out.println("Goodbye");
                    return;
                default:
                    System.out.println("Invalid");
                    break;
            }
        }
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
}
