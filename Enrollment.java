package oop_project;

/**
 *
 * @author User
 */
public class Enrollment {
    private Student student;
    private Course course;
    private Lecturer lecturer;

    public Enrollment() {
    }

    public Enrollment(Student student, Course course, Lecturer lecturer) {
        this.student = student;
        this.course = course;
        this.lecturer = lecturer;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    
    
}
