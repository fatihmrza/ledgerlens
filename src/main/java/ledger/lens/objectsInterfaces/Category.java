package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

public interface Category {
     String getName();

     String getID();

     int getParentCategoryId();

     JSONObject toJSON();


}
