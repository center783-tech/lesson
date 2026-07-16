package senior.databaseinfo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    public final String url = "jdbc:mysql://localhost:3306/school";
    public final String user = "root";
    public final String password = "Au4a83aa";

    public Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,user,password);
    }

}
