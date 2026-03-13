package Repository;

import io.github.cdimascio.dotenv.Dotenv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public Connection getDBConnection() {
        Dotenv dotenv = Dotenv.load();
        String jdbcUrl = dotenv.get("JDBC_URL");
        String user = dotenv.get("USER");
        String password = dotenv.get("PASSWORD");

        if (jdbcUrl == null || user == null || password == null) {
            throw new NullPointerException("JDBC URL, USER OR PASSWORD NULL");
        }
        try {
            return DriverManager.getConnection(jdbcUrl, user, password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
