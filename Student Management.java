import java.util.ArrayList;

class Student {
    int id;
    String name;
    int age;
    String course;

    // Constructor
    Student(int id, String name, int age, String course)
    {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Display student details
    void display() 
    {
        System.out.println("ID     : " + id);
        System.out.println("Name   : " + name);
        System.out.println("Age    : " + age);
        System.out.println("Course : " + course);
        System.out.println("----------------------");

    }
}

public class StudentManagementSystem 
{
    // ArrayList to store students
    static ArrayList<Student> students = new ArrayList<>();

    // Add Student
    static void addStudent(Student student)
    {
     students.add(student);
     System.out.println("Student added successfully");
    }

    // View All Students
    static void viewStudents()
    {
        if (students.isEmpty()) {
         System.out.println("No students found.");
        return;
    }
        System.out.println("\n Student List ");
        for (Student student : students) {
            student.display();
        }
    }

    // Search Student
    static void searchStudent(int id) 
    {
        for (Student student : students) {
            if (student.id == id) {
            System.out.println("\nStudent Found:");
            student.display();
            return;
            }
        }
         System.out.println("Student not found.");
    }

    // Update Student
    static void updateStudent(
            int id,
            String name,
            int age,
            String course) {

        for (Student student : students) 
        {
            if (student.id == id) {
                student.name = name;
                student.age = age;
                student.course = course;
                System.out.println(  "Student updated successfully");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    // Delete Student
    static void deleteStudent(int id) 
    {
        boolean removed =
            students.removeIf(student -> student.id == id);
           if (removed) 
          {
            System.out.println("Student deleted successfully!");
            }
         else 
        {
            System.out.println("Student not found");
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Add students
        addStudent( new Student(101, "Lucky", 19, "CSE"));
        addStudent( new Student(102, "Anjali", 20, "ECE") );
        addStudent( new Student(103, "Rahul", 19, "CSE"));
        addStudent( new Student(104, "Rani", 10, "AI"));

        // View students
        System.out.println("\n All Students ");
        viewStudents();
         // Search student
        System.out.println("\n Search Student ");
        searchStudent(102);
        // Update student
        System.out.println("\n Update Student ");
        updateStudent(102,"Anjali Reddy", 21,"CSE");

        // View students after update
        System.out.println("\n After Update ");
        viewStudents();
        
        // Delete student
        System.out.println("\nDelete Student ");
        deleteStudent(103);
        // View students after delete
        System.out.println("\nAfter Delete");
        viewStudents();
    }
}
