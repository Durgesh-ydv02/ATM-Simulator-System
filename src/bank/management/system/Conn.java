//package bank.management.system;
//import java.sql.*;
//public class Conn {
//    Connection c;
//    Statement s ;
//    public Conn(){
//        try{
////        Class.forName(oracle.jdbc.driver.OracleDriver);
//          String s1 = "jdbc:oracle:thin:scott/tiger@localhost:1521:orcl";
//          c = DriverManager.getConnection(s1);
//          s = c.createStatement();
//          
//        } 
//        catch(Exception e){
//         System.out.println(e);
//        }
//     }
//         
//}

package bank.management.system;
import java.sql.*;

public class Conn {
    Connection c;
    Statement s ;
    
    public Conn(){
        try {
            // Register the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // MySQL connection URL
            String url = "jdbc:mysql://localhost:3306/MY";
            
            // MySQL username and password
            String username = "root";
            String password = "tiger";
            
            // Establish the connection
            c = DriverManager.getConnection(url, username, password);
            
            // Create a statement
            s = c.createStatement();
        } catch(Exception e) {
            System.out.println(e);
        }
    }
}