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
        
        //App Loads Into Dashboard
       dashboard.setVisible(true);


        
          updateJPanel();
         dashboard.getBtnAddEmp().addActionListener(e->{
             System.out.print("Add Employee Button Clicked");
               getNewEmp();
                
         });
         
        
  
    }
    // update Panel in Dashboard by inserting dynamic values
    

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
