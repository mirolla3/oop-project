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

public Lecturer(String specialization, String Id, String Name, String Email) {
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


    

    @Override
    public void displayInfo() {
        System.out.println("Lecturer's Name:"+" "+getName());
        System.out.println("Lecturer's Email:"+" "+getEmail());
        System.out.println("Lecturer's ID:"+" "+getId());
        System.out.println("Lecturer's Courses:"+" "+getCourses());
        System.out.println("Lecturer's Specialization:"+" "+getSpecialization());

    }

}
