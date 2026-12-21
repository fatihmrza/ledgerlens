package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.CategorySummary;
import org.json.JSONObject;

public class CategorySummaries implements CategorySummary {
    private int id = 0;
    private String name = "";
    private String description = "";
    private int totalExpense = 0;
    private int transactionCount = 0;

    public CategorySummaries(int id, String name, String description){
        this.id = id;
        this.name = name;
        this.description = description;
    }


    @Override
    public int getID() {
        return id;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getTotalExpense() {
        return totalExpense;
    }

    @Override
    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public int getAverageTransactionCost() {

        return getTotalExpense() / getTransactionCount();
    }

    public JSONObject toJSON(){
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("category_id", this.getID());
        jsonObject.put("description", this.getDescription());
        jsonObject.put("category_name", this.getName());
        jsonObject.put("total_expense", this.getTotalExpense());
        jsonObject.put("number_of_transactions", this.getTransactionCount());
        jsonObject.put("average_transaction_cost", this.getAverageTransactionCost());

        return jsonObject;
    }
}

