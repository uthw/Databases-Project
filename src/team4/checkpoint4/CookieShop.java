package team4.checkpoint4;

import team4.checkpoint4.menu.CookieShopMenu;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CookieShop {
    public static final String DATABASE = "CookieShop04.db";
    public static Connection conn = null;

    public static Connection initializeDb() {
        String url = "jdbc:sqlite:" + DATABASE;
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url);
            if (conn != null) {
                DatabaseMetaData meta = conn.getMetaData();
                System.out.println("Driver: " + meta.getDriverName());
                System.out.println("Connected to database successfully.");
            } else {
                System.out.println("Connection is null.");
            }
        } catch (SQLException e) {
            System.out.println("Could not connect to database, see below.");
            System.out.println(e.getMessage());
        }

        return conn;
    }

    public static void main(String[] args) {
        conn = initializeDb();

        CookieShopMenu.optionsLoop();
    }
}
