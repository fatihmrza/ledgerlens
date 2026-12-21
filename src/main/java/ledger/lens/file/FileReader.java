package ledger.lens.file;
import java.io.StringReader;

import ledger.lens.objectsClasses.Accounts;
import ledger.lens.objectsClasses.Categories;
import ledger.lens.objectsClasses.Transactions;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import ledger.lens.objectsInterfaces.Transaction;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class FileReader {

    public static List<Transaction> loadTransactions(String pFile) throws IOException{
        List<Transaction> transactions = new ArrayList<>();
        String content = readContent(pFile);
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        try(CSVParser parser = CSVParser.parse(content, format)){
            for (CSVRecord record : parser){
                String id = record.get("id");
                String categoryId = record.get("categoryId");
                String accountId = record.get("accountId");
                LocalDateTime date = LocalDateTime.parse(record.get("date"));
                String description = record.get("description");
                double amount;
                try{
                    amount = Double.parseDouble(record.get("amount"));
                } catch (NumberFormatException e) {
                    throw new RuntimeException("entered transaction amount is not an integer.");

                }
                Transaction newTransaction = new Transactions(id, categoryId, accountId, date, amount, description);
                transactions.add(newTransaction);
            }
        }
    return transactions;


    }

    public static List<Category> loadCategories(String pFile) throws IOException{
        List<Category> categories = new ArrayList<>();
        String content = readContent(pFile);
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        try(CSVParser parser = CSVParser.parse(content, format)){
            for (CSVRecord record : parser){
                String name = record.get("name");
                String id = record.get("id");
                int parentCategoryId;
                try {
                    parentCategoryId = Integer.parseInt(record.get("parentCategoryId"));
                } catch (NumberFormatException e) {
                    throw new RuntimeException("entered category id is not an Integer.");
                }
                Category newCategory = new Categories(name, id, parentCategoryId);
                categories.add(newCategory);
            }
        }
    return categories;
    }

    public static List<Account> loadAccounts(String pFile) throws IOException{
        List<Account> accounts = new ArrayList<>();
        String content = readContent(pFile);
        CSVFormat format = CSVFormat.DEFAULT.builder().setHeader().setSkipHeaderRecord(true).get();
        try(CSVParser parser = CSVParser.parse(content, format)){
            for (CSVRecord record : parser){
                String name = record.get("name");
                String id = record.get("id");
                String currency = record.get("currency");

                Account newAccount = new Accounts(id, name, currency);
                accounts.add(newAccount);

            }
        }
        return accounts;

    }
    private static String readContent(String pFile) throws IOException {
        return Files.readString(Path.of(pFile));

    }
}
