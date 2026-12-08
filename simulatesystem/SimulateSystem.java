/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package simulatesystem1;

import java.util.Scanner;

/**
 *
 * @author sudeecemcakirbey
 */
public class SimulateSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       StudentCourseRegistration system = new StudentCourseRegistration();
        system.populateStudents();
        system.populateCourses();
        Scanner scn = new Scanner(System.in);
         while (true) {
            System.out.println("\nMenu:");
            System.out.println("1- List all Students in the system");
            System.out.println("2- List all Courses in the system");
            System.out.println("3- Register a student to a course");
            System.out.println("4- Try register a student to a course");
            System.out.println("5- Unregister a student from a course");
            System.out.println("6- Exit");
            System.out.print("Enter your choice: ");
         int choose=scn.nextInt() ;
         
         
        switch (choose) {
            case 1:
                Liststudents(system);
                break;
            case 2:
                Listcourses(system);
                break;
            case 3:
                
               registerStudenttoCourse(scn,system);
                break;
            case 4:
                 
                tryRegister(scn,system);
                break;
            case 5:
               
                unRegister(scn,system);
                break;
            case 6:
                System.out.println("Exit");
                break;
                
            default:
                System.out.println("try again.");
        }
         }
    }
        private static void Liststudents(StudentCourseRegistration system){
            System.out.println("All students: ");
            for(Student student: system.getStudents()){
                System.out.println(student.toString());
            }
        }
           private static void Listcourses( StudentCourseRegistration system){
               System.out.println("All courses: "); 
               for(Course course: system.getCourses()){
                   System.out.println(course.toString());
            }                    
        }
        private static void registerStudenttoCourse(Scanner scn, StudentCourseRegistration system){
             System.out.print("Enter student id and course id to register: ");
                    int studentId = scn.nextInt();
                    String courseId = scn.next();
                    String result= system.addRegistraiton(studentId, courseId);
                    System.out.println(result);
        }
        private static void tryRegister(Scanner scn, StudentCourseRegistration system){
            System.out.print("Enter student id and course id to try register: ");
                   int studentId = scn.nextInt();
                   String courseId = scn.next();
                   String result = system.registerOrWait(studentId, courseId);
                   System.out.println(result);
        }
        private static void unRegister(Scanner scn, StudentCourseRegistration system){
             System.out.print("Enter student id and course id to try register: ");
                  int studentId = scn.nextInt();
                   int courseId = scn.nextInt();

        }
    }


