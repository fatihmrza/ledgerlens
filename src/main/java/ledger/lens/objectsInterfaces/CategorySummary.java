package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface CategorySummary {

    String getID();

    String getName();

    BigDecimal getTotalExpense();

    String getAccountId();

    String getAccountName();

    String getCurrency();

    long getTransactionCount();

    BigDecimal getAverageTransactionCost();

    JSONObject toJSON();



}
