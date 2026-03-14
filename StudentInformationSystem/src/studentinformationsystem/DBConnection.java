package studentinformationsystem; // Make sure this matches your package name at the top!

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static Connection connection = null;

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student_information_system",
                    "root",
                    "snakez223"
                );
            }
        } catch (ClassNotFoundException | SQLException e) {
        }
        return connection; 
    }

    public static void main(String[] args) {
        getConnection();
    }
}