package oop_project;

import java.util.ArrayList;
import java.util.List;

public class College {

    private String collegeName;
    private List<Student> students;
    private List<Lecturer> lecturers;
    private List<Course> courses;

    public College() {
        this.students = new ArrayList<>();
        this.lecturers = new ArrayList<>();
        this.courses = new ArrayList<>();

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

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public void addLecturer(Lecturer lecturer) {
        lecturers.add(lecturer);
    }
    // Find Student
    public static Student findStudent(College college, String id) {

        for (Student s : college.getStudents()) {

            if (s.getId().equals(id)) {
                return s;
            }
        }

        return null;
    }

    // Find Lecturer
    public static Lecturer findLecturer(
            College college, String id) {

        for (Lecturer l : college.getLecturers()) {

            if (l.getId().equals(id)) {
                return l;
            }
        }

        return null;
    }

    // Find Course
    public static Course findCourse(
            College college, String id) {

        for (Course c : college.getCourses()) {

            if (c.getCourseId().equals(id)) {
                return c;
            }
        }

        return null;
    }

    //Linear Search
    public void searchStudentById(String x) {
        int n = students.size();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (students.get(i).getId().equals(x)) {
                System.out.println("Student found at index " + i);
                students.get(i).displayInfo();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found");
        }
    }

    //Bubble Sort
    public void sortStudentsByCGPA() {
        int n = students.size();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (students.get(j).getCGPA() > students.get(j + 1).getCGPA()) {
                    Student temp = students.get(j);
                    students.set(j, students.get(j + 1));
                    students.set(j + 1, temp);
                }
            }
        }
    }

}