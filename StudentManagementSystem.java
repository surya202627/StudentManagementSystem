package student_management_system;

import java.util.ArrayList;

public class StudentManagementSystem {

    ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    // View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // Search Student
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Delete Student
    public void deleteStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student Deleted.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }

    // Update Student Marks
    public void updateMarks(int id, double newMarks) {

        for (Student s : students) {

            if (s.getId() == id) {
                s.setMarks(newMarks);
                System.out.println("Marks Updated.");
                return;
            }
        }

        System.out.println("Student Not Found.");
    }
}