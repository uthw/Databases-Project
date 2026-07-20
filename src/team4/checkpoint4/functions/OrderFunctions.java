package team4.checkpoint4.functions;

import team4.checkpoint4.sql.SQLUtils;

import java.time.LocalDate;
import java.util.Scanner;

public class OrderFunctions {
    public static void processNewOrder(Scanner sc) {
        System.out.print("Enter order ID: ");
        int orderId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter ID of customer placing order: ");
        int customerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter promo ID: ");
        int promoId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter order date as YYYY-MM-DD (or nothing for today): ");
        String orderDate = sc.nextLine();
        if (orderDate.isEmpty()) {
            orderDate = LocalDate.now().toString();
        }

        System.out.print("Enter pay method:");
        String payMethod = sc.nextLine();

        String payStatus = "Pending";

        System.out.print("Enter final price: ");
        double finalPrice = sc.nextDouble();
        sc.nextLine();

        String sql = "INSERT INTO CUSTOMER_ORDER (OrderID, CustomerID, PromoID, OrderDate, PayMethod, PayStatus, FinalPrice) VALUES (?, ?, ?, ?, ?, ?, ?)";
        SQLUtils.updateDb(sql, orderId, customerId, promoId, orderDate, payMethod, payStatus, finalPrice);
        System.out.println("Order added");
    }

    public static void completeOrder(Scanner sc) {
        System.out.print("Enter order ID: ");
        int orderId = sc.nextInt();
        sc.nextLine();

        System.out.println("Status of this order:");
        String sql = "SELECT PayStatus FROM CUSTOMER_ORDER WHERE OrderID = ?";
        SQLUtils.runAndPrintQuery(sql, orderId);

        System.out.println("Type a number to enter a new status:");
        System.out.println("1. Pending");
        System.out.println("2. Paid");
        System.out.println("3. Cancelled");
        System.out.println("4. Returned");
        int newStatusNum = sc.nextInt();
        sc.nextLine();
        String newStatus = null;

        newStatus = switch (newStatusNum) {
            case 2 -> "Paid";
            case 3 -> "Cancelled";
            case 4 -> "Returned";
            default -> "Pending";
        };

        sql = "UPDATE CUSTOMER_ORDER SET PayStatus = ? WHERE OrderID = ?";
        SQLUtils.updateDb(sql, newStatus, orderId);
        System.out.println("Order status updated");
    }

    public static void getCompletedOrders(Scanner sc) {
        String sql = "SELECT * FROM CUSTOMER_ORDER WHERE PayStatus = 'Paid'";
        SQLUtils.runAndPrintQuery(sql);
        System.out.println("Completed orders retrieved");
    }
}
