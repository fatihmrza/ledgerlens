package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.Category;
import org.json.JSONObject;

public class Categories implements Category {
    private String name = "";
    private String id = "";
    private int parentCategoryId = 0;

    public Categories(String name, String id, int parentCategoryId){
        this.name = name;
        this.id = id;
        this.parentCategoryId = parentCategoryId;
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

    public JSONObject toJSON(){
        JSONObject jsonObject = new JSONObject();

        jsonObject.put("id", this.getID());
        jsonObject.put("name", this.getName());
        jsonObject.put("parent_category_id", this.getParentCategoryId());

        return jsonObject;
    }
}
