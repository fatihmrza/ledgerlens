package ledger.lens.objectsInterfaces;

public interface CategorySummary {

    int getID();

    String getName();

    String getDescription();

    int getTotalIncomeExpense();

    int getTransactionCount();

    int getAverageTransactionCost();

}
