package ledger.lens.objectsClasses;

import ledger.lens.objectsInterfaces.Category;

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
}
