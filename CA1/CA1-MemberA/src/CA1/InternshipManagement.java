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
public class InternshipManagement {   // InternshipManagement class manages companies, students, enquiry system functions
    
    private Company[] companies;
    private Student[] students;
    
    public InternshipManagement() {       
        createSampleData();
    }
    
    private void createSampleData() {
        
        companies = new Company[3];
        
        companies[0] = new Company("DataSys solutions", 1000.0, "Ms Lim");
        companies[1] = new Company("TechCorp Pte Ltd", 1200.0, "Mr Tan");
        companies[2] = new Company("StartupXYZ Pte Ltd", 800.0, "Mr Lee");
        
        students = new Student[3];
        
        students[0] = new Student("S2312555", "Samsudin", "DIT", companies[0], "IT Support Intern", new int[] {4, 4, 6, 2}, new int[] {75, 63, 72, 89});
        students[1] = new Student("S2312333", "John Tan", "DIT", companies[1], "Software Intern", new int[] {4, 4, 4}, new int[] {82, 78, 85});
        students[2] = new Student("S2312777", "Jia Hong", "DAAA", companies[2], "Data Analyst Intern", new int[] {3, 5, 4}, new int[] {68, 72, 70});
        
    }
    
    public void displayAllInternships() {
        
        String message = "";
        
        for (int i = 0; i < students.length; i++) {
            
            message += "Student " + (i + 1) + ":\n";
            message += "Name: " + students[i].getName() + "\n";
            message += "Student ID: " + students[i].getStudentId() + "\n";
            message += "Course: " + students[i].getCourse() + "\n";
            message += "Company: " + students[i].getCompany().getCompanyName() + "\n";
            message += "Role: " + students[i].getInternshipRole() + "\n";
            message += "Allowance: " + String.format("%.2f", students[i].getCompany().getAllowance()) + "\n";
            message += "Ratings: ";
            
            for (int k = 0; k < students[i].getMarks().length; k++) {
                
                if (k == students[i].getMarks().length - 1) {
                    
                    message += students[i].getMarks()[k] + "\n--------------------------------------\n";
                    
                } else {
                    
                    message += students[i].getMarks()[k] + ", ";
                    
                }
                
            }
            
        }
        
        JOptionPane.showMessageDialog(null, message, "All internship Records", JOptionPane.INFORMATION_MESSAGE);
     
    }
    
    public void searchByStudentName() {
        
        String input = JOptionPane.showInputDialog(null, "Enter the student name to search", "Search", JOptionPane.QUESTION_MESSAGE);
        int index = -1;
        String message = "";
        
        // The user pressed Cancel, so go back to the menu
        if (input == null) {
            
            return;
            
        }
        
        if (input.isBlank()) {
            
            Toolkit.getDefaultToolkit().beep();
            JOptionPane.showMessageDialog(null, "No student found.", "Info", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
            
        for (int i = 0; i < students.length; i++) {
            
            if (input.trim().equalsIgnoreCase(students[i].getName())) {   
                
                index = i;             

            }
           
        }
            
        
        if (index == -1) {
            
            Toolkit.getDefaultToolkit().beep();
            JOptionPane.showMessageDialog(null, "Cannot find the student \"" + input.trim() + "\"!", "Info", JOptionPane.ERROR_MESSAGE);
            
        } else {
            
            message += "Student " + (index + 1) + ":\n";
            message += "Name: " + students[index].getName() + "\n";
            message += "Student ID: " + students[index].getStudentId() + "\n";
            message += "Course: " + students[index].getCourse() + "\n";
            message += "Company: " + students[index].getCompany().getCompanyName() + "\n";
            message += "Role: " + students[index].getInternshipRole() + "\n";
            message += "Allowance: " + String.format("%.2f", students[index].getCompany().getAllowance()) + "\n\n";
            message += "Internship Score: " + String.format("%.2f", students[index].calculateOverallScore()) + "\n--------------------------------------";
              
            JOptionPane.showMessageDialog(null, message, "Student Internship Info", JOptionPane.INFORMATION_MESSAGE);
            
        }
              
    }
    
    public void searchByCompany() {
        
        String input = JOptionPane.showInputDialog(null, "Enter the company name to search", "Search", JOptionPane.QUESTION_MESSAGE);
        int index = -1;
        int count = 0;
        double totalInternshipScore = 0.0;
        String message = "";
        
        // The user pressed Cancel, so go back to the menu
        if (input == null) {
            
            return;
            
        }
        
        if (input.isBlank()) {
            
            Toolkit.getDefaultToolkit().beep();
            JOptionPane.showMessageDialog(null, "No company found.", "Company Summary", JOptionPane.ERROR_MESSAGE);
            return;
            
        }
        
        for (int i = 0; i < companies.length; i++) {
            
            if (input.trim().equalsIgnoreCase(companies[i].getCompanyName())) {
                
                index = i;
                
            }
            
        }
        
        if (index == -1) {
            
            Toolkit.getDefaultToolkit().beep();
            JOptionPane.showMessageDialog(null, "Cannot find the company \"" + input.trim() + "\"!", "Company Summary", JOptionPane.ERROR_MESSAGE);
            
        } else {
            
            for (int i = 0; i < students.length; i++) {
                
                if (students[i].getCompany().getCompanyName().equalsIgnoreCase(companies[index].getCompanyName())) {
                    
                    totalInternshipScore += students[i].calculateOverallScore();
                    count++;
                    
                }
                
            }
            
            if (count == 0) {
                
                JOptionPane.showMessageDialog(null, "No student found from the company!", "Company Summary", JOptionPane.INFORMATION_MESSAGE);
                
            } else {
                
                message += "Number of student(s) at " + companies[index].getCompanyName() + ": " + count + "\n";
                message += "Average Internship Score: " + String.format("%.2f", (totalInternshipScore / count));
           
                JOptionPane.showMessageDialog(null, message, "Company Summary", JOptionPane.INFORMATION_MESSAGE);
                
            }
            
        }
        
    }
    
    public void showEnquiryMenu() {
        
        String input;
        
        do {
        
            input = JOptionPane.showInputDialog(null, "Enter your option:\n\n1. Display all internships\n2. Search by student name\n3. Search by company\n4. Quit\n ", "Internship Enquiry System", JOptionPane.QUESTION_MESSAGE);
        
            if (input == null) {
                
                input = "4";
                
            }
            
            switch(input.trim()) {
            
                case "1": 
                    displayAllInternships();
                    break;
                
                case "2":
                    searchByStudentName();
                    break;
            
                case "3":
                    searchByCompany();
                    break;
                
                case "4":
                    int confirm = JOptionPane.showConfirmDialog(null, "Confirm quit Enquiry System?", "Confirm quit", JOptionPane.YES_NO_OPTION);
                    
                    if (confirm == JOptionPane.YES_OPTION) {    
                        
                        JOptionPane.showMessageDialog(null, "Program terminated.\nReturning back to main menu.", "Student Internship Management System", JOptionPane.INFORMATION_MESSAGE);
                        
                    } else {    
                        
                        input = "";    
                        
                    }
                    break;
                    
                default:
                    Toolkit.getDefaultToolkit().beep();
                    JOptionPane.showMessageDialog(null, "Invalid Option.\nPlease try again.", "Student Internship Management System", JOptionPane.ERROR_MESSAGE);
                    break;
                
            }
            
        } while (!input.trim().equals("4"));
        
    } 
    
}
