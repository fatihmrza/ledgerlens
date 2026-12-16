package ledger.lens;

import ledger.lens.database.DatabaseConnection;
import org.flywaydb.core.Flyway;

import javax.xml.crypto.Data;
import java.sql.SQLException;

public class Main {
    public static void main (String[] args){
        DatabaseConnection.migrate();
        try{
        DatabaseConnection connector = new DatabaseConnection();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}
