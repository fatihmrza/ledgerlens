package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

public interface Account {

    String getID();

    String getName();

    String getCurrency();

    JSONObject toJSON();
}
