import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    static Connection con;

    static final String URL = "jdbc:mysql://localhost:3306/attendance_db";

    static final String USER = "root";

    static final String PASSWORD = "";
   

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(URL,USER,  PASSWORD );

        } catch(Exception e) {

            System.out.println(e);

        }

        return con;

    }

}