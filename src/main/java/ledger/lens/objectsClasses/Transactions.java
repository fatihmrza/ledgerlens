package ledger.lens.objectsClasses;

import ledger.lens.management.Management;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import ledger.lens.objectsInterfaces.Transaction;
import org.json.JSONObject;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Date;

public class Transactions implements Transaction {
    private String id = "";
    private String categoryId = "";
    private String accountId = "";
    private final LocalDateTime date;
    private double amount = 0;
    private String description = "";
    private static  Management management;

    public Transactions(String id, String categoryId, String accountId, LocalDateTime date, double amount, String description) {
        this.id = id;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.date = date;
        this.amount = amount;
        this.description = description;
    }

    public static void setManagement(Management managementInput) {
        management = managementInput;
    }

    @Override
    public String getID() {
        return id;
    }

    @Override
    public LocalDateTime getDate() {
        return date;
    }

    @Override
    public String getAccountId() {
        return accountId;
    }

    @Override
    public double getAmount() {
        return amount;
    }

    @Override
    public String getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() throws SQLException {
        return management.findCategoryById(getCategoryId()).getFirst().getName();

    }

    public String getAccountName() throws SQLException {
        return management.findAccountById(getAccountId()).getFirst().getName();

    }

    @Override
    public String getDescription() {
        return description;
    }


    public JSONObject toJSON() throws SQLException{
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("id", this.getID());
        jsonObject.put("category_name", this.getCategoryName());
        jsonObject.put("account_name", this.getAccountName());
        jsonObject.put("amount", this.getAmount());
        jsonObject.put("description", this.getDescription());
        jsonObject.put("date", this.getDate().toString());
        return jsonObject;
    }
}