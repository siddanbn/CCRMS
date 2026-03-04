package Project1;

import java.sql.*;

public class CategoryDAO {

    public void addCategory(Category c) throws Exception{

        Connection con=DBConnection.getConnection();

        String sql="INSERT INTO categories(category_name) VALUES(?)";
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setString(1,c.getCategoryName());

        ps.executeUpdate();

        System.out.println("Category Added!");
    }
}