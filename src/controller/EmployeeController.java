/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.SQLException;
import javax.swing.JPanel;
import model.Employee;
import ui.card;
import dao.EmployeeDAO;
/**
 *
 * @author orian
 */
public class EmployeeController {
        public  static boolean updateJPanel(JPanel panel) {
  

          try {
              
         new EmployeeDAO().getAllEmployees();
     


        } catch (SQLException ex) {
            System.getLogger(StaffSync.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }   
                panel.revalidate();
                panel.repaint();
                return true;
    }
    public static  void addPanelItem(Employee emp) {
        
         panel.add(new card(id,name,job,dep,sal));

    }
}
