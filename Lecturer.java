package oop_project;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class Lecturer extends Person {
private String specialization;
private List<Course> courses;

   public Lecturer(String specialization) {
    super();
    this.specialization = specialization;
    this.courses = new ArrayList<>();
}

public Lecturer(String Id, String Name, String Email, String specialization) {
    super(Id, Name, Email);
    this.specialization = specialization;
    this.courses = new ArrayList<>();
}

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
    public void assignCourse(Course course) {
        
    courses.add(course);
    
    }
    public List<Course> getCourses() {
        return courses;
    }

    public void displayCourses() {
    for (Course course : courses) {
        System.out.println(course.getCourseName());
    }
}
    

    @Override
    public void displayInfo() {
        System.out.println("Lecturer's Name:"+" "+getName());
        System.out.println("Lecturer's Email:"+" "+getEmail());
        System.out.println("Lecturer's ID:"+" "+getId());
        System.out.print("Lecturer's Courses:");
         displayCourses();
        System.out.println("Lecturer's Specialization:"+" "+getSpecialization());

    }

}
