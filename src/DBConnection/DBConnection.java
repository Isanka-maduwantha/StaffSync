/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DBConnection;

/**
 *
 * @author orian
 */

import java.sql.*;
import java.sql.DriverManager;
import java.sql.SQLException;



public class DBConnection {
 
    private static final String URL = "jdbc:postgresql://localhost:5432/staffsync";
    private static final String USER = "postgres";      
    private static final String PASSWORD = "admin";
    private static Connection con = null;

   
    public static Connection getConnection() throws SQLException{
        
        try {
            Class.forName("org.postgresql.Driver");
            
            con = DriverManager.getConnection(URL,USER,PASSWORD);
            System.out.println("Succesfully Connected to PostgreSQL");
        }
        catch(ClassNotFoundException e) {
            System.out.println("Postgres Driver not found");
        }
        catch(SQLException e) {
            System.out.println("Connection Failed");
        }

      
        return con;
    }

}



