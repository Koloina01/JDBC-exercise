import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class App {
    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost:5432/JDBC";
        String user = "postgres";
        String password = "Kokoo271107.";

        try {
            Connection connection = DriverManager.getConnection(url, user, password);

            if (connection != null) {
                System.out.println("Successfully connected to PostgreSQL!");
            } else {
                System.out.println("Connection failed!");
            }

            connection.close();

        } catch (SQLException e) {
            System.out.println("Error while connecting: " + e.getMessage());
        }
    }
}


