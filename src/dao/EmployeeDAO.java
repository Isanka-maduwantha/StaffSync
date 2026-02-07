/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import DBConnection.DBConnection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import model.Employee;

/**
 *
 * @author orian
 */
//So this  Handles All  Operations between Database and App
public class EmployeeDAO {
    
    
    Connection con;
;

    public EmployeeDAO()  {
        try{
        this.con = DBConnection.getConnection();}
        catch(SQLException e)
        {
            System.out.println(e.getMessage());
        }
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
    public List<Employee> getAllEmployees() throws SQLException{
                List<Employee> Employees = new ArrayList<>();

        String sql = "SELECT * FROM employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        int count =1;
        while(rs.next()) {
             int id = rs.getInt("emp_id");
                  String name = rs.getString("name");
                    String job = rs.getString("job_title");
                   String dep = rs.getString("department");
                    double sal = rs.getDouble("salary");
            Employee emp = new Employee(name,job,dep,sal);
            emp.setId(id);
            //passing emp object to Employee Array list
            Employees.add(emp);
            System.out.println("Record Num: "+count++);
            
            System.out.println("Employee Name"+rs.getString("name"));
            System.out.println("Employee Department"+rs.getString("department"));
            System.out.println("Employee Salary"+rs.getString("salary")+"\n");
            
           
        }
        return Employees;
    }
    
    public ResultSet getAll() throws SQLException{
        String sql = "SELECT * FROM employee";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        return rs;
    }
    // Inserting Data
    public void insertEmployee(Employee emp) throws SQLException{
        
          String sql =
    "INSERT INTO employee(name, department,salary,job_title) VALUES (?,?, ?, ?)";
 PreparedStatement ps = con.prepareStatement(sql);
        

        try {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.setString(4,emp.getJob());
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
  
    public void updateAll(Employee emp){
        String sql = "UPDATE employee SET name = ?, department = ?, salary = ?, job_title = ? WHERE emp_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.getName());
              ps.setString(2, emp.getDepartment());
                ps.setDouble(3, emp.getSalary());
                  ps.setString(4, emp.getJob());
                    ps.setInt(5, emp.getId());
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
