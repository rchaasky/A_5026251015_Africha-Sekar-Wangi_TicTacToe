import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseManager {

    // TODO: Change these values based on your database configuration
    private static final String URL = "jdbc:postgresql://localhost:5433/game_project";
    private static final String USER = "postgres";
    private static final String PASSWORD = "RichaPostgre.064758";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}