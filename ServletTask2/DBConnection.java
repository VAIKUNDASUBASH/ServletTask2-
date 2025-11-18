package ServletTask2;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import static java.lang.Class.forName;

public class DBConnection {
    private static final String url = "jdbc:mysql://localhost:3306/userdetail19";
    private static final String username = "root";
    private static final String password = "root";
    public static Connection getDBconnect() throws ClassNotFoundException , SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection connection= DriverManager.getConnection(url,username,password);
        return connection;
    }
}