package ledger.lens.management;

import ledger.lens.file.FileReader;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import ledger.lens.objectsInterfaces.Transaction;
import ledger.lens.respositories.AccountRepository;
import ledger.lens.respositories.CategoryRepository;
import ledger.lens.respositories.TransactionRepository;
import org.flywaydb.core.internal.exception.sqlExceptions.FlywaySqlErrorCode;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class Management {
    private AccountRepository accountRepository;
    private CategoryRepository categoryRepository;
    private TransactionRepository transactionRepository;


    public void insertAccountDatabase(String pfile) throws SQLException, IOException {
        List<Account> accounts = FileReader.loadAccounts(pfile);
        for (Account account : accounts) {
            accountRepository.insert(account);

        }
    }

    public void insertCategoryDatabase(String pfile) throws SQLException, IOException {
        List<Category> categories = FileReader.loadCategories(pfile);
        for (Category category : categories) {
            categoryRepository.insert(category);
        }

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



}