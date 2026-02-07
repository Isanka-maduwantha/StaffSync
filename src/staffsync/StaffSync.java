/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package staffsync;

import DBConnection.DBConnection;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JPanel;
import ui.*;
/**
 *
 * @author orian
 */
public class StaffSync {
final static DBConnection  connection = new DBConnection();
final static Dashboard dashboard = new Dashboard();
final static JPanel panel =dashboard.getListPanel();


    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        connectTODB();
        //App Loads Into Dashboard

       dashboard.setVisible(true);
    try {
        connection.deleteData(2);
        // TODO code application logic here
    } catch (SQLException ex) {
        System.getLogger(StaffSync.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
    }

        
          updateJPanel();
         dashboard.getBtnAddEmp().addActionListener(e->{
             System.out.print("Add Employee Button Clicked");
               getNewEmp();
                
         });
         
        
  
    }
    // update Panel in Dashboard by inserting dynamic values
    public  static void updateJPanel() {
        
        panel.removeAll();
          try {
              //get result from database and use a loop to insert all the values in each row to panel
             ResultSet rs = connection.getAll();
              while(rs.next()){
                  int id = rs.getInt("emp_id");
                  String name = rs.getString("name");
                    String job = rs.getString("job_title");
                   String dep = rs.getString("department");
                    double sal = rs.getDouble("salary");
                  
                    // add card to panel
                 addPanelItem(id,name,job,dep,sal);
//             System.out.println("Id"+rs.getString("emp_id"));    
//            System.out.println("Name"+rs.getString("name"));
//            System.out.println("Department"+rs.getString("department"));
//            System.out.println("Salary"+"\n");

              };
              
     


        } catch (SQLException ex) {
            System.getLogger(StaffSync.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }   
                 panel.revalidate();
                panel.repaint();
    }
    public static  void addPanelItem(int id,String name,String job,String dep,double sal) {
         panel.add(new card(id,name,job,dep,sal));

    }
    
    public static void connectTODB(){
        try{
      connection.getConnection();}
        catch (SQLException ex){
        
        }
 
    }
    public static  void getNewEmp(){
        AddEmployee Emp = new AddEmployee();
        Emp.setVisible(true);
        Emp.getBtnSubEmp().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name =Emp.getTfEmpName().getText();
                String job =Emp.getTfEmpJob().getText();
                String department =Emp.getTfEmpDep().getText();
                double salary = Double.parseDouble(Emp.getTfEmpSal().getText());
                Emp.dispose();
                
                
                try{
                    
                    connection.insertData(name,job, department, salary);
                    updateJPanel();
                    
                }catch(SQLException err){
                    System.err.println("Error:"+err.getMessage());
                }}
        });
    }
    
}
