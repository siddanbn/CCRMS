package Project1;

import java.sql.*;

public class OfficerDAO {

    public void addOfficer(Officer o) throws Exception{

        Connection con=DBConnection.getConnection();

        String sql="INSERT INTO officers(name,department) VALUES(?,?)";
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setString(1,o.getName());
        ps.setString(2,o.getDepartment());

        ps.executeUpdate();

        System.out.println("Officer Added!");
    }
}