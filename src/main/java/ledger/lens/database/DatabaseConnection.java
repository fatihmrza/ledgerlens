package ledger.lens.database;

import org.flywaydb.core.Flyway;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public DatabaseConnection() throws SQLException {
        init();
    }

    public void init() throws SQLException{
        try(Connection connection = DatabaseConnection.getConnection()){
            System.out.println("Database connected");
        }
    }

    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(
                "jdbc:postgresql://localhost:5433/ledgerlens",
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD")
        );
    }

    public static void migrate(){
        Flyway flyway = Flyway.configure().dataSource(
                System.getenv("DB_URL"),
                System.getenv("DB_USER"),
                System.getenv("DB_PASSWORD")
        )
                .locations("classpath:migration")
                .load();
        flyway.migrate();
    }
}
