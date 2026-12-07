package oop_project;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        College college = new College();
        int choice;
        do {
            System.out.println("COURSE REGISTRATION SYSTEM ");
            System.out.println("1. Add a Course");
            System.out.println("2. Add a Student");
            System.out.println("3. Add a Lecturer");
            System.out.println("4. Register a Course for a Student");
            System.out.println("5. Register a Course for a Lecturer");
            System.out.println("6. Display College Information");
            System.out.println("7. Display All Courses");
            System.out.println("8. Display All Students");
            System.out.println("9. Display All Lecturers");
            System.out.println("10. Display Courses Taken by a Student");
            System.out.println("11. Display Courses Taught by a Lecturer");
            System.out.println("12. Quit");
            System.out.println("13. Search Student");
            System.out.println("14. Sort Students by CGPA");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                // 1. Add a Course
                case 1:
                    System.out.print("Enter Course ID: ");
                    String cId = input.nextLine();
                    System.out.print("Enter Course Name: ");
                    String cName = input.nextLine();
                    System.out.print("Enter Category: ");
                    String category = input.nextLine();
                    System.out.print("Enter Description: ");
                    String description = input.nextLine();
                    Course course = new Course( cId, cName, category, description, null );
                    college.addCourse(course);
                    System.out.println("Course added successfully!");
                    break;
                // 2. Add a Student
                case 2:
                    System.out.print("Enter Student ID: ");
                    String sId = input.nextLine();
                    System.out.print("Enter Student Name: ");
                    String sName = input.nextLine();
                    System.out.print("Enter Student Email: ");
                    String sEmail = input.nextLine();
                    System.out.print("Enter Department: ");
                    String department = input.nextLine();
                    Student student = new Student( sId, sName, sEmail, department);
                    System.out.print("Enter CGPA: ");
                    student.setCGPA( Double.parseDouble(input.nextLine()) );
                    college.addStudent(student);
                    System.out.println("Student added successfully!");
                    break;

                // 3. Add a Lecturer
                case 3:
                    System.out.print("Enter Lecturer ID: ");
                    String lId = input.nextLine();
                    System.out.print("Enter Lecturer Name: ");
                    String lName = input.nextLine();
                    System.out.print("Enter Lecturer Email: ");
                    String lEmail = input.nextLine();
                    System.out.print("Enter Specialization: ");
                    String specialization = input.nextLine();
                    Lecturer lecturer = new Lecturer(lId, lName, lEmail, specialization);
                    college.addLecturer(lecturer);
                    System.out.println("Lecturer added successfully!");
                    break;

                // 4. Register a Course for a Student
                case 4:
                    System.out.print("Enter Student ID: ");
                    String studentId = input.nextLine();
                    System.out.print("Enter Course ID: ");
                    String courseId = input.nextLine();
                    Student selectedStudent = college.findStudent(college, studentId);
                    Course selectedCourse = college.findCourse(college, courseId);
                    if (selectedStudent != null && selectedCourse != null) {
                        if (selectedCourse.getLecturer() != null) {
                            selectedStudent.registerCourse(
                                    selectedCourse,
                                    selectedCourse.getLecturer()
                            );
                            System.out.println("Registration successful!");
                        } else {
                            System.out.println("This course has no lecturer yet!" );
                        }
                    } else {
                        System.out.println("Student or Course not found!");
                    }
                    break;
                // 5. Register a Course for a Lecturer
                case 5:
                    System.out.print("Enter Course ID: ");
                    String assignCourseId = input.nextLine();
                    System.out.print("Enter Lecturer ID: ");
                    String assignLecturerId = input.nextLine();
                    Course courseToAssign= college.findCourse(college, assignCourseId);
                    Lecturer lecturerToAssign= college.findLecturer(college, assignLecturerId);
                    if (courseToAssign != null&& lecturerToAssign != null) {
                        courseToAssign.setLecturer(lecturerToAssign);
                        lecturerToAssign.assignCourse(courseToAssign);
                        System.out.println("Course registered for lecturer successfully!");
                    } else {
                        System.out.println("Course or Lecturer not found!");
                    }
                    break;
                // 6. Display College Information
                case 6:
                    System.out.println("\nCollege Name: "+ college.getCollegeName());
                    System.out.println("Number of Students: " + college.getStudents().size());
                    System.out.println("Number of Lecturers: "+ college.getLecturers().size());
                    System.out.println("Number of Courses: " + college.getCourses().size());
                    break;
                // 7. Display All Courses
                case 7:
                    for (Course c : college.getCourses()) {
                        c.displayInfo();
                    }
                    break;
                // 8. Display All Students
                case 8:
                    for (Student s : college.getStudents()) {
                        s.displayInfo();
                    }
                    break;
                // 9. Display All Lecturers
                case 9:
                    for (Lecturer l : college.getLecturers()) {
                        l.displayInfo();
                    }
                    break;
                // 10. Display Courses Taken by a Student
                case 10:
                    System.out.print("Enter Student ID: ");
                    String displayStudentId = input.nextLine();
                    Student studentToDisplay = college.findStudent(college, displayStudentId);
                    if (studentToDisplay != null) {
                        System.out.println("Student: "+ studentToDisplay.getName());
                        for (Enrollment e: studentToDisplay.getEnrollments()) {
                            System.out.println(e.getCourse().getCourseName());
                        }
                    } else {
                        System.out.println("Student not found!");
                    }
                    break;
                // 11. Display Courses Taught by a Lecturer
                case 11:
                    System.out.print("Enter Lecturer ID: ");
                    String displayLecturerId = input.nextLine();
                    Lecturer lecturerToDisplay= college.findLecturer(college, displayLecturerId);
                    if (lecturerToDisplay != null) {
                        System.out.println("Lecturer: "+ lecturerToDisplay.getName());
                        lecturerToDisplay.displayCourses();
                    } else {
                        System.out.println("Lecturer not found!");
                    }
                    break;
                // 12. Quit
                case 12:
                    System.out.println("Thank you for using the system!");
                    break;
                // 13. Search Student
                case 13:
                    System.out.print("Enter Student ID: ");
                    String searchId = input.nextLine();
                    college.searchStudentById(searchId);
                    break;
                // 14. Sort Students
                case 14:
                    college.sortStudentsByCGPA();
                    System.out.println("Students sorted by CGPA:");
                    for (Student s : college.getStudents()) {
                        s.displayInfo();
                    }
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 12);
        input.close();
    }
    
}