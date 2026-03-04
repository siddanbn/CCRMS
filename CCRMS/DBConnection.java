package Project1;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() throws Exception {

        String url="jdbc:mysql://localhost:3306/ccrm";
        String user="root";
        String password="Siddhan@0579";

        return DriverManager.getConnection(url,user,password);
    }
}