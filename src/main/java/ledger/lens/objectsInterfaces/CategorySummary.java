package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

public interface CategorySummary {

    int getID();

    String getName();

    String getDescription();

    int getTotalExpense();

    int getTransactionCount();

    int getAverageTransactionCost();

    JSONObject toJSON();


}
