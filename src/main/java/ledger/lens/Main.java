package ledger.lens;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.handler.RESTHandler;
import ledger.lens.management.Management;
import ledger.lens.objectsClasses.Categories;
import ledger.lens.objectsClasses.Transactions;
import ledger.lens.objectsInterfaces.Category;
import ledger.lens.objectsInterfaces.Transaction;
import ledger.lens.respositories.AccountRepository;
import ledger.lens.respositories.CategoryRepository;
import ledger.lens.respositories.TransactionRepository;
import org.flywaydb.core.Flyway;

import javax.xml.crypto.Data;
import java.io.IOException;
import java.sql.SQLException;

public class Main {
    public static void main (String[] args){
        DatabaseConnection.migrate();
        try{
        DatabaseConnection connector = new DatabaseConnection();

        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

        AccountRepository accountRepository = new AccountRepository();
        CategoryRepository categoryRepository = new CategoryRepository();
        TransactionRepository transactionRepository = new TransactionRepository();

        Management management = new Management(accountRepository, categoryRepository, transactionRepository);
        Transactions.setManagement(management);
        Categories.setManagement(management);
        RESTHandler handler = new RESTHandler(management, 8080);


    }
}
