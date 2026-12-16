/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA1;

import javax.swing.JOptionPane;
import java.awt.Toolkit;

/**
 *
 * @author wanyo
 */
public class InternshipUser {   // InternshipUser class contains the main method to start the application.
    
    public static void main(String [] args) {
        
        InternshipManagement manager = new InternshipManagement();
        String input;
        
        do {
        
            input = JOptionPane.showInputDialog(null, "Enter your option:\n\n1. Internship Enquiry System\n2. Internship Admin System\n3. Quit\n ", "Student Internship Management System", JOptionPane.QUESTION_MESSAGE);
        
            if (input == null) {
                
                input = "3";
                
            }
            
            switch(input.trim()) {
            
                case "1": 
                    manager.showEnquiryMenu();
                    break;
                
                case "2":
                    // My teammate built the Admin System, so it is not part of this repository
                    JOptionPane.showMessageDialog(null, "The Admin System is not included in this version.", "Internship Admin System", JOptionPane.INFORMATION_MESSAGE);
                    break;
            
                case "3":
                    int confirm = JOptionPane.showConfirmDialog(null, "Confirm quit Student Internship Management System?", "Confirm quit", JOptionPane.YES_NO_OPTION);
                    
                    if (confirm == JOptionPane.YES_OPTION) {
                        
                        JOptionPane.showMessageDialog(null, "Program terminated.\nThank you!", "Student Internship Management System", JOptionPane.INFORMATION_MESSAGE);
                        
                    } else {
                        
                        input = "";
                        
                    } 
                    break;             
                    
                default:
                    Toolkit.getDefaultToolkit().beep();
                    JOptionPane.showMessageDialog(null, "Invalid Option.\nPlease try again.", "Student Internship Management System", JOptionPane.ERROR_MESSAGE);
                    break;
                    
            }
            
        } while (!input.trim().equals("3"));
 
    }
    
}

