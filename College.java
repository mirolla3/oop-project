package oop_project;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author User
 */
public class College {
 

    private String collegeName;
    private List<Student> students;
    private List<Lecturer> lecturers;
    private List<Course> courses;

    public College() {
        this.students=new ArrayList<>();
        this.lecturers=new ArrayList<>();
        this.courses=new ArrayList<>();

    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public List<Student> getStudents() {
        return students;
    }

    public void setStudents(List<Student> students) {
        this.students = students;
    }

    public List<Lecturer> getLecturers() {
        return lecturers;
    }

    public void setLecturers(List<Lecturer> lecturers) {
        this.lecturers = lecturers;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
    
    public void addStudent(Student student){
    students.add(student);
    }
    public void addCourse(Course course){
    courses.add(course);
    }
    public void addLecturer (Lecturer lecturer){
        lecturers.add(lecturer);
    }
    
}
