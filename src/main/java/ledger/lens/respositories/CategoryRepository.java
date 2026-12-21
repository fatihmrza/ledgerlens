package ledger.lens.respositories;

import ledger.lens.database.DatabaseConnection;
import ledger.lens.objectsClasses.Categories;
import ledger.lens.objectsInterfaces.Category;
import org.flywaydb.core.internal.sqlscript.SqlStatement;

import javax.xml.crypto.Data;
import javax.xml.transform.Result;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoryRepository {

    public void insert(Category category) throws SQLException {
        String sql = """
                INSERT INTO categories 
                (id, name, parentCategoryId)
                Values (?,?,?)
                    ON CONFLICT (id) DO NOTHING
                
                """;

        try(Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, category.getID());
            statement.setString(2, category.getName());
            statement.setInt(3, category.getParentCategoryId());

            statement.executeUpdate();
        }
    }

    public List<Category> findById(String id) throws SQLException{
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories WHERE id = ?";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,id);
            ResultSet result = statement.executeQuery();
            while (result.next()){
                String resultId = result.getString("id");
                String resultName = result.getString("name");
                int resultParent = result.getInt("parentCategoryId");
                Category newCategory = new Categories(resultName, resultId, resultParent);
                categories.add(newCategory);
            }
        }
        return categories;
    }

    public List<Category> findByParentId(String id) throws SQLException{
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories WHERE parentCategoryId = ?";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,id);
            ResultSet result = statement.executeQuery();
            while (result.next()){
                String resultId = result.getString("id");
                String resultName = result.getString("name");
                String resultParent = result.getString("parentCategoryId");

                int resultParentInt = 0;
                try{
                     resultParentInt = Integer.parseInt(resultParent);
                } catch (NumberFormatException e) {
                    throw new RuntimeException(e);
                }

                Category newCategory = new Categories(resultName, resultId, resultParentInt);
                categories.add(newCategory);
            }

        }
        return categories;
    }

    public List<Category> findAll() throws SQLException{
        List<Category> categories = new ArrayList<>();
        String sql = "SELECT * FROM categories";
        try(Connection connection = DatabaseConnection.getConnection();
        PreparedStatement statement = connection.prepareStatement(sql)){
            ResultSet result = statement.executeQuery();
            while(result.next()){
                String id = result.getString("id");
                String name = result.getString("name");
                int parentCategoryId = result.getInt("parentCategoryId");

                Category newCategory = new Categories(name, id, parentCategoryId);
                categories.add(newCategory);

            }
        }
        return categories;
    }
}
