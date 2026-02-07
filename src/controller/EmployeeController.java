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
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import ui.AddEmployee;
/**
 *
 * @author orian
 */
public class EmployeeController  {
        EmployeeDAO dao ;
        public  EmployeeController() {
            this.dao =new EmployeeDAO();
        }
        JPanel panel ;
       
        public   boolean updateJPanel(JPanel panel) {
  
            this.panel = panel;

              panel.removeAll();
         List<Employee> Employees;
            try {
                Employees = dao.getAllEmployees();
                        for(Employee emp : Employees) {
                            panel.add( addPanelItem(emp));
                         }
                        
            } catch (SQLException ex) {
                System.getLogger(EmployeeController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
 
     

                panel.revalidate();
                panel.repaint();
                return true;
    }
        public  card addPanelItem(Employee emp) {
        
         return new card(
                 emp.getId(),
                 emp.getName(),
                 emp.getJob(),
                 emp.getDepartment(),
                 emp.getSalary()
         );

    }
        

          public   void getNewEmp(){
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
                        Employee emp = new Employee(name,job,department,salary);
                
                try{
                        dao.insertEmployee(emp);
                        updateJPanel(panel);
          
                    
                }catch(SQLException err){
                    System.err.println("Error:"+err.getMessage());
                }}
        });
    }
}
