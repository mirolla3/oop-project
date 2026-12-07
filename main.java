package oop_project;

public class mainClass {

    public static void main(String[] args) {
        College college = new College();

        Lecturer l1 = new Lecturer("L1", "Ahmed", "ahmed@gmail.com", "CS");
        Lecturer l2 = new Lecturer("L2", "Sara", "sara@gmail.com", "IS");

        Course c1 = new Course("CS101", "OOP", "Core", "Java programming", l1);
        Course c2 = new Course("IS102", "Database", "Core", "SQL basics", l2);

        Student s1 = new Student("S1", "Noura", "noura@gmail.com", "CS");
        s1.setCGPA(3.1);
        Student s2 = new Student("S2", "Ali", "ali@gmail.com", "IS");
        s2.setCGPA(3.8);
        Student s3 = new Student("S3", "Omar", "omar@gmail.com", "CS");
        s3.setCGPA(2.6);

        l1.assignCourse(c1);
        l2.assignCourse(c2);

        s1.registerCourse(c1, l1);
        s2.registerCourse(c1, l1);
        s2.registerCourse(c2, l2);
        s3.registerCourse(c2, l2);

        college.addLecturer(l1);
        college.addLecturer(l2);
        college.addCourse(c1);
        college.addCourse(c2);
        college.addStudent(s1);
        college.addStudent(s2);
        college.addStudent(s3);

        s1.displayInfo();
        System.out.println();
        l1.displayInfo();
        System.out.println();
        c1.displayInfo();
        System.out.println();

        college.searchStudentById("S2");
        System.out.println();

        college.sortStudentsByCGPA();
        for (int i = 0; i < college.getStudents().size(); i++) {
            college.getStudents().get(i).displayInfo();
            System.out.println();
        }
    }
}