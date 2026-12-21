package ledger.lens.objectsClasses;

import ledger.lens.management.Management;
import ledger.lens.objectsInterfaces.Category;
import org.json.JSONObject;

import java.sql.SQLException;

public class Categories implements Category {
    private String name = "";
    private String id = "";
    private int parentCategoryId = 0;
    private static Management management;

    public Categories(String name, String id, int parentCategoryId){
        this.name = name;
        this.id = id;
        this.parentCategoryId = parentCategoryId;
    }

    public static void setManagement(Management managementInput){
        management = managementInput;
    }

    public String getName() {
        return name;
    }

    public String getID() {
        return id;
    }

    public int getParentCategoryId() {
        return parentCategoryId;
    }

    public String getParentCategoryName() throws SQLException {
        if (this.getParentCategoryId() == 0){
            return "None";
        }
        return management.findCategoryById(String.valueOf(this.getParentCategoryId())).getFirst().getName();
    }

    public JSONObject toJSON() throws SQLException{
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("name", this.getName());
        jsonObject.put("parent_category", this.getParentCategoryName());

        return jsonObject;
    }
}
