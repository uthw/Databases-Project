package team4.checkpoint4.sql;

import team4.checkpoint4.CookieShop;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;

public class SQLUtils {
    /**
     * Creates a PreparedStatement using a query with placeholders and any number of arguments to fill them.
     *
     * @param sql  the SQL query to execute as a PreparedStatement
     * @param args the values for each placeholder, allowed types are int, string, boolean, and double
     * @return the created PreparedStatement
     * @throws SQLException if there is an error creating the PreparedStatement
     */
    private static PreparedStatement createPreparedStatement(String sql, Object... args) throws SQLException {
        int questionMarkCount = sql.length() - sql.replace("?", "").length();
        if (questionMarkCount != args.length) {
            System.out.println("Warning: arguments provided to addEntry are different from number of placeholders in SQL");
        }

        PreparedStatement preparedStatement = CookieShop.conn.prepareStatement(sql);
        for (int i = 0; i < args.length; i++) {
            int sqlIndex = i + 1;
            if (args[i] instanceof Integer) {
                preparedStatement.setInt(sqlIndex, (Integer) args[i]);
            } else if (args[i] instanceof String) {
                preparedStatement.setString(sqlIndex, (String) args[i]);
            } else if (args[i] instanceof Boolean) {
                preparedStatement.setBoolean(sqlIndex, (Boolean) args[i]);
            } else if (args[i] instanceof Double) {
                preparedStatement.setDouble(sqlIndex, (Double) args[i]);
            } else {
                System.out.println("Unsupported object: " + args[i].getClass());
            }
        }

        return preparedStatement;
    }

    /**
     * Sets up a PreparedStatement to run a SQL select/read query on the database and prints out formatted results.
     *
     * @param sql  the SQL query to execute as a PreparedStatement
     * @param args the values for each placeholder, allowed types are int, string, boolean, and double
     */
    public static void runAndPrintQuery(String sql, Object... args) {
        try (PreparedStatement stmt = createPreparedStatement(sql, args)) {
            ResultSet rs = stmt.executeQuery();
            ResultSetMetaData rsmd = rs.getMetaData();
            int columnCount = rsmd.getColumnCount();

            // Print column names
            for (int i = 1; i <= columnCount; i++) {
                System.out.print(rsmd.getColumnName(i));
                System.out.print("\t");
            }
            System.out.println();

            // Print data
            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    System.out.print(rs.getString(i));
                    System.out.print("\t");
                }
                System.out.println();
            }

            rs.close();
        } catch (SQLException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    /**
     * Sets up a PreparedStatement to run a SQL update/write query on the database with the provided arguments.
     *
     * @param sql  the SQL query to execute as a PreparedStatement
     * @param args the values for each placeholder, allowed types are int, string, boolean, and double
     */
    public static void updateDb(String sql, Object... args) {
        try (PreparedStatement stmt = createPreparedStatement(sql, args)) {
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }

    /**
     * Asks the user for a column in the table and guides them through editing it.
     *
     * @param sc         the input buffer
     * @param tableName  the name of the table to edit
     * @param primaryKey the primary key of the table to edit
     * @param columns    the columns available to edit
     */
    public static void editTable(Scanner sc, String tableName, String primaryKey, String[] columns) {
        System.out.print("Enter the " + primaryKey + " of the entry to edit: ");
        int id = sc.nextInt();
        sc.nextLine();

        // Create a list of columns mapped to numbers
        for (int i = 0; i < columns.length; i++) {
            int sqlIndex = i + 1;
            System.out.println(sqlIndex + ". " + columns[i]);
        }

        System.out.print("Enter the number of the column you want to edit: ");
        int num = sc.nextInt(); // 1-indexed number given by the user
        sc.nextLine();

        String toBeEdited = columns[num - 1]; // Column name the user wants to edit

        System.out.print("Enter a new value for " + toBeEdited + ": ");
        String newValue = sc.nextLine();

        String sql = "UPDATE " + tableName + " SET " + toBeEdited + " = ? WHERE " + primaryKey + " = ?";
        updateDb(sql, newValue, id);
        System.out.println("Edit completed");
    }

    public static void deleteRowFromTable(Scanner sc, String tableName, String primaryKey) {
        System.out.print("Enter the " + primaryKey + " of the entry to delete: ");
        int id = sc.nextInt(); // The primary key the user wants to delete
        sc.nextLine();

        // tableName and primaryKey are always hardcoded, so they are safe to concatenate.
        String sql = "DELETE FROM " + tableName + " WHERE " + primaryKey + " = ?";
        updateDb(sql, id);
        System.out.println("Delete completed");
    }

    public static void searchTable(Scanner sc, String tableName, String[] columnsToSearch) {
        System.out.print("Enter the search term: ");
        String searchTerm = sc.nextLine();

        StringBuilder sql = new StringBuilder("SELECT * FROM " + tableName + " WHERE ");
        for (int i = 0; i < columnsToSearch.length; i++) {
            sql.append(columnsToSearch[i]).append(" LIKE ?");
            if (i < columnsToSearch.length - 1) {
                sql.append(" OR ");
            }
        }
        sql.append(";");

        String[] args = new String[columnsToSearch.length];
        for (int i = 0; i < columnsToSearch.length; i++) {
            args[i] = "%" + searchTerm + "%";
        }
        runAndPrintQuery(sql.toString(), (Object[]) args);

        System.out.println("Search completed");
    }
}
