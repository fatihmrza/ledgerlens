package ledger.lens.respositories;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.objectsClasses.Transactions;
import ledger.lens.objectsInterfaces.Transaction;
import org.flywaydb.core.internal.database.base.Database;

import javax.xml.crypto.Data;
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
}
