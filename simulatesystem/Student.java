/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulatesystem1;

import java.util.ArrayList;

/**
 *
 * @author sudeecemcakirbey
 */
public class Student {
  private int id;
    String name;
    private String standing;
    private int totalRegisterCreditHrs;
    private  ArrayList <Course> registeredCourses;
    private  static int maxNumRegisteredCourses;
    private  static int maxRegisteredCreditHrs;


    
    public Student(){
        
    }
    
    public Student(int id, String name,String standing){
        this.name=name;
        this.id=id;
        this.standing=standing;
    }
    
    public String getStanding(){
        return standing;
     
    }
    
    public int getId(){
        return id;
    }
    
    public String getName(){
        return name;
    }
   
   
    
    public int getTotalRegisteredCreditHrs(){    
        return totalRegisterCreditHrs;
    }
    
    public static int getmaxNumRegisteredCourses(){
        return maxNumRegisteredCourses;
    }
    
    public static int getmaxRegisteredCreditHrs(){
        return maxRegisteredCreditHrs;
    }
    
    @Override
    public String toString(){    
        
        return "name: "+name+"id: "+id+"standing: "+standing;      
    }   
    
}

