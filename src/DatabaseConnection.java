import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/buildsphere";

    private static final String USER = "root";

    private static final String PASSWORD = "0706";

    public static Connection getConnection() throws SQLException {

        Connection connection =
                DriverManager.getConnection(URL, USER, PASSWORD);
        return connection;
    }
}
