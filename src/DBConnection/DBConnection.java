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
    private static final String PASSWORD = "1234";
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
    // Selecting 
    public void selectViaId(int id) throws SQLException{
        String sql = "SELECT * FROM employee WHERE emp_id = ?";
         PreparedStatement ps = con.prepareStatement(sql);
        
         ps.setInt(1, id);   // 1 → first ?
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
        System.out.println(rs.getString("name"));
        }

    }
    public void selectAll() throws SQLException{
        String sql = "SELECT * FROM employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        int count =1;
        while(rs.next()) {
            System.out.println("Record Num: "+count++);
            System.out.println("Employee Name"+rs.getString("name"));
            System.out.println("Employee Department"+rs.getString("department"));
            System.out.println("Employee Salary"+rs.getString("salary")+"\n");
        }
    }
    
    public ResultSet getAll() throws SQLException{
        String sql = "SELECT * FROM employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        return rs;
    }
    // Inserting Data
    public void insertData(String name,String job,String dep,double sal) throws SQLException{
        
          String sql =
    "INSERT INTO employee(name, department,salary,job_title) VALUES (?,?, ?, ?)";
 PreparedStatement ps = con.prepareStatement(sql);
        

        try {
            ps.setString(1, name);
            ps.setString(2, dep);
            ps.setDouble(3, sal);
            ps.setString(4,job);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

           int rows = ps.executeUpdate();
           displayCrud( "row inserted",rows);
    }
    // Delete Data
    public void deleteData(int id) throws SQLException{
        String sql = "DELETE FROM employee WHERE emp_id = ?";
        
        PreparedStatement ps = con.prepareStatement(sql);
        try{
            
        ps.setInt(1,id);
        }
        catch(SQLException ex){
            System.out.println(ex.getMessage()); 
        }
                int rows = ps.executeUpdate();
        System.out.println(rows + " row deleted");
        
    }
    
    //Update data
  
    public void updateAll(int id,String name,String dep,String job,double sal){
        String sql = "UPDATE employee SET name = ?, department = ?, salary = ?, job_title = ? WHERE emp_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
              ps.setString(2, dep);
                ps.setDouble(3, sal);
                  ps.setString(4, job);
                    ps.setInt(5, id);
                int rows = ps.executeUpdate();
                displayCrud( "row Updated",rows);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void updateSalary(int id,double sal){
        String sql = "UPDATE employee SET salary = ? WHERE emp_id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, sal);
              ps.setInt(2, id);

                int rows = ps.executeUpdate();
                displayCrud( "row Updated",rows);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }

    }
    public void updateName(int id,String name){
                String sql = "UPDATE employee SET name = ? WHERE emp_id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
              ps.setInt(2, id);

                int rows = ps.executeUpdate();
                displayCrud( "row Updated",rows);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void updateJob(int id,String job){
                String sql = "UPDATE employee SET job_title = ? WHERE emp_id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, job);
              ps.setInt(2, id);

                int rows = ps.executeUpdate();
                displayCrud( "row Updated",rows);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    public void updateDepartment(int id,String dep){
                String sql = "UPDATE employee SET department = ? WHERE emp_id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, dep);
              ps.setInt(2, id);

                int rows = ps.executeUpdate();
                displayCrud( "row Updated",rows);
        } catch (SQLException ex) {
            System.getLogger(DBConnection.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void displayCrud(String msg,int rows){
             
        System.out.println(rows + msg);
    }
}



