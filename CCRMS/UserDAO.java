package Project1;

import java.sql.*;

public class UserDAO {

    public void register(User u) throws Exception{
        Connection con=DBConnection.getConnection();

        String sql="INSERT INTO users(name,password,role,email) VALUES(?,?,?,?)";
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setString(1,u.getName());
        ps.setString(2,u.getPassword());
        ps.setString(3,u.getRole());
        ps.setString(4,u.getEmail());

        ps.executeUpdate();
        System.out.println("User Registered!");
    }

    public User login(String name,String password) throws Exception{

        Connection con=DBConnection.getConnection();

        String sql="SELECT * FROM users WHERE name=? AND password=?";
        PreparedStatement ps=con.prepareStatement(sql);

        ps.setString(1,name);
        ps.setString(2,password);

        ResultSet rs=ps.executeQuery();

        if(rs.next()){
            return new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("role"),
                rs.getString("email")
            );
        }
        return null;
    }
}