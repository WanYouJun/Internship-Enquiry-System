/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA1;

/**
 *
 * @author wanyo
 */
public class Student {  // Student class stores student internship details
    
    private String studentId;
    private String name;
    private String course;
    private Company company;
    private String internshipRole;
    
    private int[] weeks;
    private int[] marks;
    
    public Student(String studentId, String name, String course, Company company, String internshipRole, int[] weeks, int[] marks) {
        
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.company = company;
        this.internshipRole = internshipRole;
        this.weeks = weeks;
        this.marks = marks;
        
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public String getCourse() {
        return course;
    }
    
    public Company getCompany() {
        return company;
    }
    
    public String getInternshipRole() {
        return internshipRole;
    }
    
    public int[] getMarks() {
        return marks;
    }
    
    public int[] getWeeks() {
        return weeks;
    }
    
    private int getGradePoint(int mark) {
        
        if (mark >= 80) {
            
            return 4;
            
        } else if (mark >= 70) {
            
            return 3;
            
        } else if (mark >= 60) {
            
            return 2;
            
        } else if (mark >= 50) {
            
            return 1;
            
        } else {
            
            return 0;
            
        }
        
    }
    
    public double calculateOverallScore() {
        
        int totalWeightedGradePoint = 0;
        int totalWeeks = 0;
        
        for (int i = 0; i < weeks.length; i++) {
            
            totalWeightedGradePoint += weeks[i] * getGradePoint(marks[i]);
            
            totalWeeks += weeks[i];
            
        }
        
        if (totalWeeks == 0) {
            
            return 0.0;
            
        } else {
            
            return (double) totalWeightedGradePoint / totalWeeks;
            
        } 
        
    }
    
}
