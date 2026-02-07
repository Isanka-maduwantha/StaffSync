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
import controller.EmployeeController;
/**
 *
 * @author orian
 */
public class StaffSync {
final static DBConnection  connection = new DBConnection();
final static Dashboard dashboard = new Dashboard();
final static JPanel panel =dashboard.getListPanel();
 final static EmployeeController empController =new EmployeeController() ;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        //App Loads Into Dashboard
       dashboard.setVisible(true);

      updatePanel() ;
          
         dashboard.getBtnAddEmp().addActionListener(e->{
             System.out.print("Add Employee Button Clicked");
               empController.getNewEmp();
                
         });
         
        
  
    }
    // update Panel in Dashboard by inserting dynamic values
    
public static void updatePanel() {
  empController.updateJPanel(panel);
}
  
    
}
