/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CA1;

/**
 *
 * @author wanyo
 */
public class Company {  // Company class stores internship company details
    
    private String companyName;
    private double allowance;
    private String contactPerson;
    
    public Company(String companyName, double allowance, String contactPerson) {
        
        this.companyName = companyName;
        this.allowance = allowance;
        this.contactPerson = contactPerson;
        
    }
    
    public String getCompanyName() { 
        return companyName;
    }
    
    public double getAllowance() {  
        return allowance;  
    }
    
    public String getContactPerson() {  
        return contactPerson;   
    }
} 
