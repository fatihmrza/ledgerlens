package ledger.lens.handler;

import io.javalin.Javalin;
import io.javalin.http.Context;
import ledger.lens.management.Management;
import ledger.lens.objectsInterfaces.Account;
import ledger.lens.objectsInterfaces.Category;
import org.json.JSONArray;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RESTHandler {
    private Management management;


    public RESTHandler(Management management, int port){
        this.management = management;

        Javalin.create(config -> {
            config.routes.get("/accounts", ctx -> getAccounts(ctx));
            config.routes.get("/categories", ctx -> getCategories(ctx));
            config.routes.get("/transactions", ctx -> getTransactions(ctx));
            config.routes.get("/accounts/{id}", ctx -> getAccountsById(ctx));
            config.routes.get("/categories/{id}", ctx -> getCategoriesById(ctx));
            config.routes.get("/transactions/{id}", ctx -> getTransactionsById(ctx));
        }).start(port);
    }

    private void getAccounts(Context ctx){
        try {
            List<Account> accounts = management.findAllAccount();
            if (accounts.isEmpty()){
                ctx.status(404).result("404 not found");
                return;
            }

            JSONArray jsonArray = new JSONArray();

            for (Account account : accounts){
                jsonArray.put(account.toJSON());
            }

            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));
        } catch (SQLException e) {
            ctx.status(404).result("404 not found");
        }

    }

    private void getCategories(Context ctx){
        String parentId = ctx.queryParam("parentId");

        try{
            List<Category> categories = new ArrayList<>();
            if (parentId == null) {
                categories = management.findAllCategory();

            }
            else {
                categories = management.findCategoryByParentId(parentId);
            }

            JSONArray jsonArray = new JSONArray();

            for (Category category : categories){
                jsonArray.put(category.toJSON());
            }
            ctx.contentType("application/json; charset=UTF-8");
            ctx.result(jsonArray.toString(2));
        } catch (SQLException e) {
            ctx.status(404).result("404 not found");
    }





}
