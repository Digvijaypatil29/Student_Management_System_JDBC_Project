package student.manage;

import java.sql.Connection;
import java.sql.DriverManager;


public class CP {

    static Connection con;

    public static Connection createC(){
        try{
            //load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create the connection...
            String user = "root";
            String password = "Digvijay@2912";
            String url = "jdbc:mysql://localhost:3306/Student_Management";

            con = DriverManager.getConnection(url, user, password);

        } catch (Exception e){
            e.printStackTrace();
        }
        return con;
    }
}
