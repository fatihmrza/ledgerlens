package ledger.lens.respositories;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.objectsClasses.CategorySummaries;
import ledger.lens.objectsClasses.Transactions;
import ledger.lens.objectsInterfaces.CategorySummary;
import ledger.lens.objectsInterfaces.Transaction;
import org.flywaydb.core.internal.database.base.Database;

import javax.xml.crypto.Data;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransactionRepository {

    public void insert(Transaction transaction) throws SQLException {
        String sql = """
                INSERT INTO transactions
                (id, categoryId, accountId, date, amount, description)
                Values (?,?,?,?,?,?)
                    ON CONFLICT (id) DO NOTHING
                
                """;

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, transaction.getID());
            statement.setString(2, transaction.getCategoryId());
            statement.setString(3, transaction.getCategoryId());
            statement.setObject(4, transaction.getDate());
            statement.setDouble(5, transaction.getAmount());
            statement.setString(6, transaction.getDescription());

            statement.executeUpdate();
        }
    }

    /**
     * insert all transactions instances into database and transactions are skipped, which already exist.
     * @param transactions transaction instances
     * @throws SQLException if the database query fails
     */
    public void insertAll(List<Transaction> transactions) throws SQLException{
        int count = 0;
        String sql = """
    INSERT INTO transactions
    (id, categoryId, accountId, date, amount, description)
    VALUES (?, ?, ?, ?, ?, ?)
        ON CONFLICT (id) DO NOTHING
    
    """;

        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            for (Transaction transaction : transactions ){
                statement.setString(1, transaction.getID());
                statement.setString(2, transaction.getCategoryId());
                statement.setString(3, transaction.getAccountId());
                statement.setObject(4, transaction.getDate());
                statement.setDouble(5, transaction.getAmount());
                statement.setString(6, transaction.getDescription());

                statement.addBatch();
                count+=1;
            }
            statement.executeBatch();

        }
        System.out.println("Readed: " + transactions.size() + " elements, Inserted into DB: " + count + " elements.");

    }

    public List<Transaction> findById(String id) throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE id = ?";

        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);

            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultCategoryId = result.getString("categoryId");
                String resultAccountId = result.getString("accountId");
                LocalDateTime date = result.getObject("date", LocalDateTime.class);
                Double amount = result.getDouble("amount");
                String description = result.getString("description");

                Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, date, amount, description);

                transactions.add(newTransaction);
            }
        }
        return transactions;
    }

    public List<Transaction> findByCategoryId(String id) throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transcations WHERE categoryId = ?";

        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);

            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultCategoryId = result.getString("categoryId");
                String resultAccountId = result.getString("accountId");
                LocalDateTime date = result.getObject("date", LocalDateTime.class);
                Double amount = result.getDouble("amount");
                String description = result.getString("description");

                Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, date, amount, description);

                transactions.add(newTransaction);


            }
        }
        return transactions;
    }

    public List<Transaction> findByAccountId(String id) throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE accountId = ?";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, id);
            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultCategoryId = result.getString("categoryId");
                String resultAccountId = result.getString("accountId");
                LocalDateTime resultDate = result.getObject("date", LocalDateTime.class);
                Double resultAmount = result.getDouble("amount");
                String resultDescription = result.getString("description");

                Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, resultDate, resultAmount, resultDescription);
                transactions.add(newTransaction);

            }

        }
        return transactions;
    }

    public List<Transaction> findBetween(LocalDateTime start, LocalDateTime end) throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE date >= ? AND date < ?";

        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setObject(1, start);
            statement.setObject(2, end);

            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultCategoryId = result.getString("categoryId");
                String resultAccountId = result.getString("accountId");
                LocalDateTime resultDate = result.getObject("date", LocalDateTime.class);
                Double resultAmount = result.getDouble("amount");
                String resultDescription = result.getString("description");

                Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, resultDate,  resultAmount, resultDescription);
                transactions.add(newTransaction);
            }
        }
        return transactions;
    }

    public List<Transaction> findAll() throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions";

        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultCategoryId = result.getString("categoryId");
                String resultAccountId = result.getString("accountId");
                LocalDateTime resultDate = result.getObject("date", LocalDateTime.class);
                Double resultAmount = result.getDouble("amount");
                String resultDescription = result.getString("description");

                Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, resultDate, resultAmount, resultDescription);
                transactions.add(newTransaction);
            }
        }
        return transactions;
    }

    /**
     * Returns spending summaries grouped by category and account.
     * Only negative transactions count as expenses.
     *
     * @param accountId account to include, or null for all accounts
     * @param categoryId category to include, or null for all categories
     * @param dateFrom first day to include, or null for no lower limit
     * @param dateTo first day to exclude, or null for no upper limit
     * @return the matching summaries, or an empty list if there are none
     * @throws SQLException if the database query fails
     */
    public List<CategorySummary> findTransactionSummaries(String accountId, String categoryId, LocalDate dateFrom, LocalDate dateTo) throws SQLException{
        StringBuilder sql = new StringBuilder("""
                SELECT c.id AS category_id,
                    c.name AS category_name,
                    a.id AS account_id,
                    a.name AS account_name,
                    a.currency,
                    COUNT(*) AS expense_count,
                    SUM(-t.amount) AS total_expense,
                    ROUND(AVG(-t.amount), 2) AS average_expense
                FROM  transactions t
                JOIN categories c on c.id = t.categoryId
                JOIN accounts a ON a.id = t. accountId
                WHERE t.amount < 0
                """);

        List<Object> params = new ArrayList<>();

        if (accountId != null){
            sql.append(" AND t.accountId = ?");
            params.add(accountId);
        }

        if (categoryId != null){
            sql.append(" AND c.id = ?");
            params.add(categoryId);
        }

        if (dateFrom != null){
            sql.append(" AND date >= ?");
            params.add(dateFrom);
        }

        if (dateTo != null){
           sql.append(" AND date < ?");
           params.add(dateTo);
        }
        sql.append(" GROUP BY c.id, c.name, a.id, a.name, a.currency");

        List<CategorySummary> summaries = new ArrayList<>();
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql.toString())){
            for (int i = 0; i < params.size(); i++){
                statement.setObject(i+1, params.get(i));
            }
            ResultSet result = statement.executeQuery();
            while(result.next()){
                String rCategoryId = result.getString("category_id");
                String rCategoryName = result.getString("category_name");
                String rAccountId = result.getString("account_id");
                String rAccountName = result.getString("account_name");
                String rCurrency = result.getString("currency");
                long rCount = result.getLong("expense_count");
                BigDecimal rTotal = result.getBigDecimal("total_expense");
                BigDecimal rAverage = result.getBigDecimal("average_expense");

                summaries.add(new CategorySummaries(rCategoryId, rCategoryName, rAccountName, rCurrency, rAccountId,
                        rTotal, rCount, rAverage));
            }
        }
        return summaries;
    }
}
