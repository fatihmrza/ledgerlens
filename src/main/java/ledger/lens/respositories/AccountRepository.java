package ledger.lens.respositories;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.objectsClasses.Accounts;
import ledger.lens.objectsInterfaces.Account;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class AccountRepository {

    public void insert(Account account) throws SQLException {
        String sql = """
                INSERT INTO accounts
                    (id, name, currency)
                Values(?,?,?)    
                    ON CONFLICT (id) DO NOTHING
                
                """;
        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,account.getID());
            statement.setString(2, account.getName());
            statement.setString(3, account.getCurrency());

            statement.executeUpdate();

        }
    }

    public List<Account> findById(String id) throws SQLException{
        List<Account> accounts = new ArrayList<>();
        String  sql = "SELECT * FROM accounts WHERE id = ?";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,id);
            ResultSet result = statement.executeQuery();
            while (result.next()){
                String resultId = result.getString("id");
                String resultName = result.getString("name");
                String resultCurrency = result.getString("currency");
                Account newAccount = new Accounts(resultId, resultName, resultCurrency);
                accounts.add(newAccount);
            }
        }
        return accounts;
    }

    public List<Account> findAll() throws SQLException{
        List<Account> accounts = new ArrayList<>();
        String sql = "SELECT * FROM accounts";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            ResultSet result = statement.executeQuery();
            while(result.next()){
                String resultId = result.getString("id");
                String resultName = result.getString("name");
                String resultCurrency = result.getString("currency");

                Account newAccount = new Accounts(resultId, resultName, resultCurrency);
                accounts.add(newAccount);
            }
        }
        return accounts;
    }
}
