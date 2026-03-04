package Project1;

import java.sql.*;

public class ComplaintDAO {

    public void addComplaint(Complaint c) throws Exception{

        Connection con=DBConnection.getConnection();

        String sql="INSERT INTO complaints(user_id,category_id,officer_id,description) VALUES(?,?,?,?)";
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setInt(1,c.getUserId());
        ps.setInt(2,c.getCategoryId());
        ps.setInt(3,c.getOfficerId());
        ps.setString(4,c.getDescription());

        ps.executeUpdate();

        System.out.println("Complaint Added!");
    }

    // JOIN QUERY
    public void viewComplaints() throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = """
            SELECT u.name,
                   c.category_name,
                   o.name AS officer,
                   cp.description,
                   cp.status
            FROM complaints cp
            JOIN users u ON cp.user_id = u.id
            JOIN categories c ON cp.category_id = c.id
            JOIN officers o ON cp.officer_id = o.id
        """;

        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {

            System.out.println(
                rs.getString("name") + " | " +
                rs.getString("category_name") + " | " +
                rs.getString("officer") + " | " +
                rs.getString("description") + " | " +
                rs.getString("status")
            );
        }
    }
}