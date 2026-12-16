package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.Account;

public class Accounts implements Account {
    private String id = "";
    private String name = "";
    private String currency = "";

    public Accounts(String id, String name, String currency){
        this.id = id;
        this.name = name;
        this.currency = currency;
    }

    public String getID() {
        return id;
    }

    public String getCurrency() {
        return currency;
    }

    public String getName() {
        return name;
    }
}
