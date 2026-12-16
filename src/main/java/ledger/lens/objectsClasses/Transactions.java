package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.Transaction;

import java.time.LocalDateTime;
import java.util.Date;

public class Transactions implements Transaction {
    private String id = "";
    private String categoryId = "";
    private String accountId = "";
    private LocalDateTime date;
    private double amount = 0;
    private String description = "";

    public Transactions(String id, String categoryId, String accountId, LocalDateTime date, double amount, String description){
        this.id = id;
        this.categoryId = categoryId;
        this.accountId = accountId;
        this.date= date;
        this.amount = amount;
        this.description = description;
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

    @Override
    public String getDescription() {
        return description;
    }
}
