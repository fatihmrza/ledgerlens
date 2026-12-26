package ledger.lens.handler;

import com.aayushatharva.brotli4j.common.annotations.Local;
import io.javalin.Javalin;
import io.javalin.http.Context;
import ledger.lens.management.Management;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import ledger.lens.objectsInterfaces.CategorySummary;
import ledger.lens.objectsInterfaces.Transaction;
import org.json.JSONArray;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class RESTHandler {
    private Management management;


    public RESTHandler(Management management, int port) {
        this.management = management;

        Javalin.create(config -> {
            config.routes.get("/accounts", ctx -> getAccounts(ctx));
            config.routes.get("/categories", ctx -> getCategories(ctx));
            config.routes.get("/categories/summaries", ctx -> getCategorySummaries(ctx));
            config.routes.get("/transactions", ctx -> getTransactions(ctx));
            config.routes.get("/accounts/{id}", ctx -> getAccountsById(ctx));
            config.routes.get("/categories/{id}", ctx -> getCategoriesById(ctx));
            config.routes.get("/transactions/{id}", ctx -> getTransactionsById(ctx));
        }).start(port);
    }

    private void getAccounts(Context ctx) {
        try {
            List<Account> accounts = management.findAllAccount();
            if (accounts.isEmpty()) {
                ctx.status(404).result("404 not found");
                return;
            }

            JSONArray jsonArray = new JSONArray();

            for (Account account : accounts) {
                jsonArray.put(account.toJSON());
            }

            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));
        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
        }

    }

    private void getCategories(Context ctx) {
        String parentId = ctx.queryParam("parentId");

        try {
            List<Category> categories = new ArrayList<>();
            if (parentId == null) {
                categories = management.findAllCategory();

            } else {
                categories = management.findCategoryByParentId(parentId);
            }

            if (categories.isEmpty()){
                ctx.status(404).result("404 not found");
                return;
            }

            JSONArray jsonArray = new JSONArray();

            for (Category category : categories) {
                jsonArray.put(category.toJSON());
            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));
        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
            return;
        }
    }

    private void getTransactions(Context ctx) {
        String accountId = ctx.queryParam("accountId");
        String categoryId = ctx.queryParam("categoryId");
        String startParam = ctx.queryParam("start");
        String endParam = ctx.queryParam("end");

        LocalDateTime start = startParam == null ? null : LocalDateTime.parse(startParam);
        LocalDateTime end = endParam == null ? null : LocalDateTime.parse(endParam);


        try {
            JSONArray jsonArray = new JSONArray();
            List<Transaction> transactions = management.findTransactions(accountId, categoryId, start, end);

            if (transactions.isEmpty()){
                ctx.status(404).result("404 not found");
                return;
            }

            for (Transaction transaction : transactions) {
                jsonArray.put(transaction.toJSON());

            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));

        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
            return;
        }

    }

    private void getAccountsById(Context ctx) {
        String id = ctx.pathParam("id");

        try {
            JSONArray jsonArray = new JSONArray();
            List<Account> accounts = management.findAccountById(id);

            if (accounts.isEmpty()) {
                ctx.status(404).result("404 not found");
                return;
            }

            for (Account account : accounts) {
                jsonArray.put(account.toJSON());
            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));

        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
        }

    }

    private void getTransactionsById(Context ctx) {
        String id = ctx.pathParam("id");

        try {
            JSONArray jsonArray = new JSONArray();
            List<Transaction> transactions = management.findTransactionById(id);

            if (transactions.isEmpty()) {
                ctx.status(400).result("404 not found");
                return;
            }

            for (Transaction transaction : transactions) {
                jsonArray.put(transaction.toJSON());

            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));

        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
        }
    }

    private void getCategoriesById(Context ctx) {
        String id = ctx.pathParam("id");

        try {
            JSONArray jsonArray = new JSONArray();
            List<Category> categories = management.findCategoryById(id);

            if (categories.isEmpty()){
                ctx.status(404).result("404 not found");
                return;
            }

            for (Category category : categories) {
                jsonArray.put(category.toJSON());
            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));

        } catch (SQLException e) {
            ctx.status(400).result("An error occurred");
        }


    }

    private void getCategorySummaries(Context ctx){
        try{
            String startDate = ctx.queryParam("start");
            String endDate = ctx.queryParam("end");

            LocalDate dateFrom = startDate == null ? null : LocalDate.parse(startDate);
            LocalDate dateTo = endDate == null ? null : LocalDate.parse(endDate);

            String accountId = ctx.queryParam("accountId");
            String categoryId = ctx.queryParam("categoryId");

            List<CategorySummary> summaries = management.findTransactionSummaries(accountId, categoryId, dateFrom, dateTo);

            if (summaries.isEmpty()){
                ctx.status(404).result("404 not found");
                return;
            }

            JSONArray jsonArray = new JSONArray();
            for(CategorySummary summary : summaries){
                jsonArray.put(summary.toJSON());
            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));
        }
        catch (DateTimeParseException e){
            ctx.status(400).result("date format must be yyyy-MM-dd");

        }
        catch (SQLException e){
            ctx.status(400).result("An error occurred");
        }
    }
}
