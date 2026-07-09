package vehicleslist;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class vehicle {

    static String url = "jdbc:mysql://localhost:3306/vehicles";
    static String user = "root";
    static String password = "Logarithik005*";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

}