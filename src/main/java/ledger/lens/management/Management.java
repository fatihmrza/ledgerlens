package ledger.lens.management;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.file.FileReader;
import ledger.lens.objectsClasses.Transactions;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import ledger.lens.objectsInterfaces.CategorySummary;
import ledger.lens.objectsInterfaces.Transaction;
import ledger.lens.respositories.AccountRepository;
import ledger.lens.respositories.CategoryRepository;
import ledger.lens.respositories.TransactionRepository;
import org.flywaydb.core.internal.exception.sqlExceptions.FlywaySqlErrorCode;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Management {
    private AccountRepository accountRepository;
    private CategoryRepository categoryRepository;
    private TransactionRepository transactionRepository;

    public Management(AccountRepository accountRepository, CategoryRepository categoryRepository, TransactionRepository transactionRepository){
        this.accountRepository = accountRepository;
        this.categoryRepository = categoryRepository;
        this.transactionRepository = transactionRepository;
    }


    public void insertAccountDatabase(String pfile) throws SQLException, IOException {
        List<Account> accounts = FileReader.loadAccounts(pfile);
        int count = 0;
        for (Account account : accounts) {
            accountRepository.insert(account);
            count +=1;

        }
        System.out.println("Readed: " + accounts.size() + " elements, Inserted into DB: " + count + " elements.");
    }

    public void insertCategoryDatabase(String pfile) throws SQLException, IOException {
        int count = 0;
        List<Category> categories = FileReader.loadCategories(pfile);
        for (Category category : categories) {
            categoryRepository.insert(category);
            count +=1;
        }
        System.out.println("Readed: " + categories.size() + " elements, Inserted into DB: " + count + " elements.");

    }

    public void insertTransactionDatabase(String pfile) throws SQLException, IOException {
        List<Transaction> transactions = FileReader.loadTransactions(pfile);
        transactionRepository.insertAll(transactions);
    }

    public List<Account> findAccountById(String id) throws SQLException{
        return accountRepository.findById(id);
    }

    public List<Account> findAllAccount() throws SQLException {
        return accountRepository.findAll();
    }

    public List<Transaction> findTransactionById(String id) throws SQLException {
        return transactionRepository.findById(id);
    }

    public List<Transaction> findTransactionByAccountId(String id) throws SQLException {
        return transactionRepository.findByAccountId(id);
    }

    public List<Transaction> findTransactionByCategoryId(String id) throws SQLException {
        return transactionRepository.findByCategoryId(id);
    }

    public List<Transaction> findTransactionBetweenDates(LocalDateTime start, LocalDateTime end) throws SQLException{
        return transactionRepository.findBetween(start, end);
    }

    public List<Transaction> findAllTransaciton() throws SQLException {
        return transactionRepository.findAll();
    }

    public List<Category> findCategoryById(String id) throws SQLException{
        return categoryRepository.findById(id);
    }

    public List<Category> findCategoryByParentId(String id) throws SQLException{
        return categoryRepository.findByParentId(id);
    }

    public List<Category> findAllCategory() throws SQLException{
        return categoryRepository.findAll();
    }

    public List<Transaction> findTransactions(String accountId, String categoryId, LocalDateTime start, LocalDateTime end) throws SQLException{
        List<Transaction> transactions = new ArrayList<>();
        List<Object> params = new ArrayList<>();
        List<String> conditions = new ArrayList<>();

        if (accountId !=null){
            conditions.add("accountId = ?");
            params.add(accountId);
        }

        if (categoryId != null){
            conditions.add("categoryId = ?");
            params.add(categoryId);
        }

        if (start != null){
            conditions.add("date >= ?");
            params.add(start);
        }

        if (end !=null){
            conditions.add("date < ? ");
            params.add(end);
        }

        String sql = "SELECT * FROM transactions";
        if (!conditions.isEmpty()){
            sql += " WHERE " + String.join(" AND ", conditions);
        }

        else {
            return this.findAllTransaciton();
            }

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){

            for (int i = 0; i < params.size(); i++){
                statement.setObject(i+1, params.get(i));
            }

            try(ResultSet resultSet = statement.executeQuery();){
                while(resultSet.next()){
                    String resultId = resultSet.getString("id");
                    String resultCategoryId = resultSet.getString("categoryId");
                    String resultAccountId = resultSet.getString("accountId");
                    LocalDateTime resultDate = resultSet.getObject("date", LocalDateTime.class);
                    Double amount = resultSet.getDouble("amount");
                    String description = resultSet.getString("description");

                    Transaction newTransaction = new Transactions(resultId, resultCategoryId, resultAccountId, resultDate, amount, description);
                    transactions.add(newTransaction);
                }
            }
        }
        return transactions;
    }

    public List<CategorySummary> findTransactionSummaries(String accountId, String categoryId, LocalDate dateFrom, LocalDate dateTo) throws SQLException{
        return transactionRepository.findTransactionSummaries(accountId, categoryId, dateFrom, dateTo);
    }


}