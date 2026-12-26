package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.CategorySummary;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.time.LocalDate;

public class CategorySummaries implements CategorySummary {
    private String id = "";
    private String name = "";
    private String accountName;
    private String currency;
    private String accountId;
    private BigDecimal totalExpense;
    private long transactionCount;
    private BigDecimal averageExpense;

    public CategorySummaries(String id, String name, String accountName, String currency, String accountId, BigDecimal totalExpense, long transactionCount,
                             BigDecimal averageExpense){
        this.id = id;
        this.name = name;
        this.accountName = accountName;
        this.currency = currency;
        this.accountId = accountId;
        this.totalExpense = totalExpense;
        this.transactionCount = transactionCount;
        this.averageExpense = averageExpense;

    }


    @Override
    public String getID() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public BigDecimal getTotalExpense() {
        return totalExpense;
    }

    @Override
    public String getAccountName(){
        return this.accountName;
    }
    @Override
    public String getCurrency() {
        return currency;
    }

    @Override
    public String getAccountId(){
        return this.accountId;
    }

    @Override
    public long getTransactionCount() {
        return transactionCount;
    }

    @Override
    public BigDecimal getAverageTransactionCost() {
        return averageExpense;
    }

    @Override
    public JSONObject toJSON(){
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("category_name", this.getName());
        jsonObject.put("account_name", this.accountName);
        jsonObject.put("currency", this.currency);
        jsonObject.put("total_expense", this.getTotalExpense());
        jsonObject.put("number_of_transactions", this.getTransactionCount());
        jsonObject.put("average_transaction_cost", this.getAverageTransactionCost());

        return jsonObject;
    }
}

