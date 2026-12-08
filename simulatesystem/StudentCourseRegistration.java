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
public class StudentCourseRegistration {
 private ArrayList<Registration> registrations = new ArrayList<>();
    private ArrayList<Registration> waitingList = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Course> courses = new ArrayList<>();
    private ArrayList<Registration> registraitons= new ArrayList<>();
    
    public StudentCourseRegistration() {

    }

    public void populateStudents() {

        students.add(new Student(10,  " HasanHasan ", " Freshmen "));
        students.add(new Student(11,  " AhmetMehmet ", " Sophomore "));
        students.add(new Student(22, " HasanHüseyin ", " Junior "));
        students.add(new Student(13, " AyseFatma ", " Senior "));
        students.add(new Student(9, " KazımKazım ", " Freshmen "));
        students.add(new Student(123, " LaleCeren ", " Sophomore "));
        students.add(new Student(666, " HaleJale ", " Junior "));
        students.add(new Student(4004, " OblidiOblada ", " Senior "));
        students.add(new Student(42, " SelenSeren ", " Freshmen "));
        students.add(new Student(2459, " MustafaKeser ", " Sophomore "));
        students.add(new Student(7, " SudeCansu ", " Junior " ));

    }

    public void populateCourses() {
        courses.add(new Course("Programming ", " cs0 ",  1,  2));
        courses.add(new Course("Mathemathics ", " ee2 ",  2,  2));
        courses.add(new Course("Software ", " cs1 ",  1,  2));
        courses.add(new Course("Circuits ", " ee3 ",  3,  3));
        courses.add(new Course("UnderwaterVoleyball ", " uw1 ",  1,  3));
        courses.add(new Course("PrinciplesOfLife ", " po17 ",  4,  616));
        courses.add(new Course("CriticalThinking ", " a11 ",  42,  42));
    }

    public ArrayList<Student> getStudents(){
        return students;
    }
    
    public ArrayList<Course> getCourses(){
        return courses;
    }
    
    
    public String addRegistraiton(int studentId, String courseId) {
       Student studentadd = null;
       Course coruseadd = null;
       
       boolean studentIdexist=false;
       for(Student student : students){
           if (student.getId()==studentId){
               studentIdexist=true;
               studentadd=student;              
               break;
           }
       } 
        if (!studentIdexist){
            return "UnknownStudentId";
        } 
        
        boolean courseIdexist=false;
        for (Course course: courses){
            if (course.getId()==courseId){
                courseIdexist=true;
                coruseadd=course;
                break;
            }
        }
          
        if (!courseIdexist){
            return "UnknownCourseId";
        }
        
               
        if(studentadd.getStanding().equals("Senior")){
            if ((studentadd.getTotalRegisteredCreditHrs()+(coruseadd.getCreditHrs()*0.2))>Student.getmaxRegisteredCreditHrs()){
                return "exceedingMaxCourseHours";
            }
            
                       
            
        }
        return null;
    } 
 
    


    public String registerOrWait(int studentId, String courseId) {
            Student studentadd = null;
       Course coruseadd = null;
       
       boolean studentIdexist=false;
       for(Student student : students){
           if (student.getId()==studentId){
               studentIdexist=true;
               studentadd=student;              
               break;
           }
       } 
        if (!studentIdexist){
            return "UnknownStudentId";
        } 
        
        boolean courseIdexist=false;
        for (Course course: courses){
            if (course.getId()==courseId){
                courseIdexist=true;
                coruseadd=course;
                break;
            }
        }
          
        if (!courseIdexist){
            return "UnknownCourseId";
        }
        
            return "AlreadyOnWaitingList"; //üstü yok
        }
    //  bekleme listesi olan kurslar kontrol edilecek.
    
 


     public void unregister(int studentId, String courseId) {
        
        Registration registrationRemove=null;
        for (Registration registration: registraitons){
            if(registration.getStudent().getId()==studentId && registration.getCourse().getId().equals(courseId)){
                registrationRemove=registration;
                break;
            }
            
        }
        if(registrationRemove != null){
            registrations.remove(registrationRemove);
            
            Course courseRemove = registrationRemove.getCourse();
            Student studentRemove = registrationRemove.getStudent();
            courseRemove.setClassSize(courseRemove.getClassSize()-1);
            
           // kayıt edilip edilmediğine bakılacak. 
        }
    }
     
     
    

}

