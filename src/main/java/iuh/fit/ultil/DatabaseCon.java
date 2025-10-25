package iuh.fit.ultil;

import org.mariadb.jdbc.Connection;

public class DatabaseCon {
    private static String dbName = "quanlynhanvien";
    private static String dbUrl = "jdbc:mariadb://localhost:3306/" + dbName;
    private static String dbUser = "root";
    private static String dbPass = "root";

    public static Connection getConnection() {
        try {
            Class.forName("org.mariadb.jdbc.Driver");
            return (Connection) java.sql.DriverManager.getConnection(dbUrl, dbUser, dbPass);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
