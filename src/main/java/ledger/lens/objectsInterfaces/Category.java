package ledger.lens.objectsInterfaces;

import org.json.JSONObject;

import java.sql.SQLException;

public interface Category {
     String getName();

     String getID();

     int getParentCategoryId();

     JSONObject toJSON() throws SQLException;


}
