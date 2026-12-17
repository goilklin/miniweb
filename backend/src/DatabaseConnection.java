package minimweb.backend.src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String HOST =
    System.getenv().getOrDefault("MYSQL_HOST", "localhost");

    private static final String URL =
    "jdbc:mysql://" + HOST + ":3306/miniweb";

    private static final String USER =
        System.getenv("MYSQL_USER");

    private static final String PASSWORD =
        System.getenv("MYSQL_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (USER == null || PASSWORD == null) {
            throw new IllegalStateException(
                "Les variables MYSQL_USER et MYSQL_PASSWORD ne sont pas définies."
            );
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}