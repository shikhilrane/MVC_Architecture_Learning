package DBConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DbConnection {
    public static Connection getConnection(){
        Connection connection;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/MVC_DB", "root", "Shikhil@4");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return connection;
    }
}
