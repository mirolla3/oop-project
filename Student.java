
package oop_project;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Student extends Person{
      private double CGPA;
      private String department;
      private List<Enrollment> enrollments;

    public Student(String Id,String Name,String Email,String department) {
        super(Id,Name,Email);
        this.department = department;
        CGPA=0;
        enrollments =new ArrayList<>();
        
    }
    

    public Student() {
        super();
        department="no department";
        CGPA=0;
        enrollments = new ArrayList<>();
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
     public void registerCourse(Enrollment enrollment) {
        enrollments.add(enrollment);
    }
    public void registerCourse(Course course, Lecturer lecturer) {
        Enrollment enrollment = new Enrollment(this, course, lecturer);
        enrollments.add(enrollment);
    }
    public double getCGPA() {
        return CGPA;
    }

    public void setCGPA(double CGPA) {
        this.CGPA = CGPA;
    }
      
      
    @Override
    public void displayInfo() {
    System.out.println("Student ID"+" "+getId());
    System.out.println("Student's Name"+" "+getName());
    System.out.println("Student's Department"+" "+getDepartment());
    System.out.println("Student's Email"+" "+getEmail());
    System.out.println("Student's CGPA"+" "+getCGPA());

    }
    
    
}
