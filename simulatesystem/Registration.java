/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simulatesystem1;

/**
 *
 * @author sudeecemcakirbey
 */
public class Registration {
  
    private Student student;
    private Course course;
    
    
    public Registration(Student student, Course course){
        this.course=course;
        this.student=student;
    }
    
    public Student getStudent(){
        return student;
    }
    
    public Course getCourse(){
        return course;
    }
    
    
}

