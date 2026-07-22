package team4.checkpoint4.functions;

import team4.checkpoint4.sql.SQLUtils;

import java.util.Scanner;

public class Reports {


    public static void totalItemsPurchasedByCustomer() {
        String sql =
                "SELECT C.CustomerID, C.FirstName, C.LastName, " +
                "SUM(OD.Quantity) AS TotalItemsPurchased " +
                "FROM CUSTOMER C " +
                "JOIN CUSTOMER_ORDER CO ON C.CustomerID = CO.CustomerID " +
                "JOIN ORDER_DETAIL OD ON CO.OrderID = OD.OrderID " +
                "GROUP BY C.CustomerID, C.FirstName, C.LastName " +
                "ORDER BY TotalItemsPurchased DESC";

        SQLUtils.runAndPrintQuery(sql);
    }


    public static void mostPopularCookie() {
        String sql =
                "SELECT C.CookieID, C.Flavor, " +
                "SUM(OD.Quantity) AS TotalQuantitySold " +
                "FROM COOKIE C " +
                "JOIN ORDER_DETAIL OD ON C.CookieID = OD.CookieID " +
                "GROUP BY C.CookieID, C.Flavor " +
                "ORDER BY TotalQuantitySold DESC " +
                "LIMIT 1";

        SQLUtils.runAndPrintQuery(sql);
    }


    public static void mostUsedSupplier() {
        String sql =
                "SELECT S.SupplyID, S.SupplyName, " +
                "SUM(OD.Quantity) AS TotalItemsSold " +
                "FROM SUPPLY S " +
                "JOIN COOKIE_SUPPLY CS ON S.SupplyID = CS.SupplyID " +
                "JOIN ORDER_DETAIL OD ON CS.CookieID = OD.CookieID " +
                "GROUP BY S.SupplyID, S.SupplyName " +
                "ORDER BY TotalItemsSold DESC " +
                "LIMIT 1";

        SQLUtils.runAndPrintQuery(sql);
    }


    public static void customerWithMostOrders() {
        String sql =
                "SELECT C.CustomerID, C.FirstName, C.LastName, " +
                "COUNT(CO.OrderID) AS NumberOfOrders " +
                "FROM CUSTOMER C " +
                "JOIN CUSTOMER_ORDER CO ON C.CustomerID = CO.CustomerID " +
                "GROUP BY C.CustomerID, C.FirstName, C.LastName " +
                "ORDER BY NumberOfOrders DESC " +
                "LIMIT 1";

        SQLUtils.runAndPrintQuery(sql);
    }

 
    public static void filterCookiesByFlavorAndDate(Scanner sc) {
        System.out.print("Enter cookie flavor: ");
        String flavor = sc.nextLine();

        System.out.print("Enter cutoff date as YYYY-MM-DD: ");
        String cutoffDate = sc.nextLine();

        String sql =
                "SELECT DISTINCT C.CookieID, C.Flavor, C.UnitPrice, " +
                "CO.OrderDate " +
                "FROM COOKIE C " +
                "JOIN ORDER_DETAIL OD ON C.CookieID = OD.CookieID " +
                "JOIN CUSTOMER_ORDER CO ON OD.OrderID = CO.OrderID " +
                "WHERE C.Flavor LIKE ? " +
                "AND CO.OrderDate < ? " +
                "ORDER BY CO.OrderDate";

        SQLUtils.runAndPrintQuery(
                sql,
                "%" + flavor + "%",
                cutoffDate
        );
    }
}