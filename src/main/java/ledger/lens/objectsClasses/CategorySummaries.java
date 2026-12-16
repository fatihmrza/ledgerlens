package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.CategorySummary;

public class CategorySummaries implements CategorySummary {
    private int id = 0;
    private String name = "";
    private String description = "";
    private int totalIncomeExpense = 0;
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
    public int getTotalIncomeExpense() {
        return totalIncomeExpense;
    }

    @Override
    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public int getAverageTransactionCost() {

        return getTotalIncomeExpense() / getTransactionCount();
    }
}

