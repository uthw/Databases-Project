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
        System.out.println("0. Exit");
    }

    public static void optionsLoop() {
        int choice = -1;

        while (choice != 0) {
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
                    Reports.totalItemsPurchasedByCustomer();
                    break;
                case 9:
                    Reports.mostPopularCookie();
                    break;
                case 10:
                    Reports.customerWithMostOrders();
                    break;
                case 11:
                    Reports.filterCookiesByFlavorAndDate(scanner);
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
}
