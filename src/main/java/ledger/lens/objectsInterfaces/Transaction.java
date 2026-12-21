package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Date;

public interface Transaction {

    String getID();

    String getCategoryId();

    String getAccountId();

    LocalDateTime getDate();

    double getAmount();

    String getDescription();

    JSONObject toJSON() throws SQLException;

}
