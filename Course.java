package oop_project;

/**
 *
 * @author User
 */
public class Course {
private String courseId;
private String courseName;
private String category;
private String description;
private Lecturer lecturer;

    public Course() {
    }

    public Course(String courseId, String courseName, String category, String description, Lecturer lecturer) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.category = category;
        this.description = description;
        this.lecturer = lecturer;
    }

    public String getCourseId() {
        return courseId;
    }

    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }
    
    public void displayInfo() {
    System.out.println("Course name:"+" "+getCourseName());
    System.out.println("Course ID:"+" "+getCourseId());
    System.out.println("Course Category:"+" "+getCategory());
    System.out.println("Description:"+" "+getDescription());
    System.out.println("Lecturer Name: " + getLecturer().getName());
 
    }

}
