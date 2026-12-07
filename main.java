
package oop_project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        College college = new College();

        int choice;

        do {
            System.out.println("\n===== COURSE REGISTRATION SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Lecturer");
            System.out.println("3. Add Course");
            System.out.println("4. Register Course for Student");
            System.out.println("5. Display Students");
            System.out.println("6. Display Lecturers");
            System.out.println("7. Display Courses");
            System.out.println("8. Search Student");
            System.out.println("9. Sort Students by CGPA");
            System.out.println("10. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    // Add Student
                    System.out.print("Enter Student ID: ");
                    String sId = input.nextLine();

                    System.out.print("Enter Student Name: ");
                    String sName = input.nextLine();

                    System.out.print("Enter Student Email: ");
                    String sEmail = input.nextLine();

                    System.out.print("Enter Department: ");
                    String department = input.nextLine();

                    Student student = new Student(
                        sId, sName, sEmail, department
                    );

                    System.out.print("Enter CGPA: ");
                    student.setCGPA(
                        Double.parseDouble(input.nextLine())
                    );

                    college.addStudent(student);

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    // Add Lecturer
                    System.out.print("Enter Lecturer ID: ");
                    String lId = input.nextLine();

                    System.out.print("Enter Lecturer Name: ");
                    String lName = input.nextLine();

                    System.out.print("Enter Lecturer Email: ");
                    String lEmail = input.nextLine();

                    System.out.print("Enter Specialization: ");
                    String specialization = input.nextLine();

                    Lecturer lecturer = new Lecturer(
                        lId, lName, lEmail, specialization
                    );

                    college.addLecturer(lecturer);

                    System.out.println("Lecturer added successfully!");
                    break;

                case 3:
                    // Add Course
                    System.out.print("Enter Course ID: ");
                    String cId = input.nextLine();

                    System.out.print("Enter Course Name: ");
                    String cName = input.nextLine();

                    System.out.print("Enter Category: ");
                    String category = input.nextLine();

                    System.out.print("Enter Description: ");
                    String description = input.nextLine();

                    System.out.print("Enter Lecturer ID: ");
                    String lecturerId = input.nextLine();

                    Lecturer courseLecturer =
                        findLecturer(college, lecturerId);

                    if (courseLecturer != null) {

                        Course course = new Course(
                            cId, cName, category,
                            description, courseLecturer
                        );

                        college.addCourse(course);
                        courseLecturer.assignCourse(course);

                        System.out.println("Course added successfully!");

                    } else {
                        System.out.println("Lecturer not found!");
                    }
                    break;

                case 4:
                    // Register Course for Student
                    System.out.print("Enter Student ID: ");
                    String studentId = input.nextLine();

                    System.out.print("Enter Course ID: ");
                    String courseId = input.nextLine();

                    Student selectedStudent =
                        findStudent(college, studentId);

                    Course selectedCourse =
                        findCourse(college, courseId);

                    if (selectedStudent != null &&
                        selectedCourse != null) {

                        selectedStudent.registerCourse(
                            selectedCourse,
                            selectedCourse.getLecturer()
                        );

                        System.out.println("Registration successful!");

                    } else {
                        System.out.println(
                            "Student or Course not found!"
                        );
                    }
                    break;

                case 5:
                    // Display Students
                    for (Student s : college.getStudents()) {
                        s.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 6:
                    // Display Lecturers
                    for (Lecturer l : college.getLecturers()) {
                        l.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 7:
                    // Display Courses
                    for (Course c : college.getCourses()) {
                        c.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 8:
                    // Search Student
                    System.out.print("Enter Student ID: ");
                    String searchId = input.nextLine();

                    college.searchStudentById(searchId);
                    break;

                case 9:
                    // Sort Students by CGPA
                    college.sortStudentsByCGPA();

                    System.out.println("Students sorted by CGPA!");

                    for (Student s : college.getStudents()) {
                        s.displayInfo();
                        System.out.println("----------------");
                    }
                    break;

                case 10:
                    System.out.println("Thank you for using the system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 10);

        input.close();
    }

    // Find Student by ID
    public static Student findStudent(College college, String id) {

        for (Student s : college.getStudents()) {
            if (s.getId().equals(id)) {
                return s;
            }
        }

        return null;
    }

    // Find Lecturer by ID
    public static Lecturer findLecturer(College college, String id) {

        for (Lecturer l : college.getLecturers()) {
            if (l.getId().equals(id)) {
                return l;
            }
        }

        return null;
    }

    // Find Course by ID
    public static Course findCourse(College college, String id) {

        for (Course c : college.getCourses()) {
            if (c.getCourseId().equals(id)) {
                return c;
            }
        }

        return null;
    }
}
