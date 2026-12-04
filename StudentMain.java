class Student {

    private int id;
    private String name;
    private int marks;

    public Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getMarks() {
        return marks;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
    }

    public void calculateGrade() {

        if (marks >= 90) {
            System.out.println("Grade: A");
        } else if (marks >= 75) {
            System.out.println("Grade: B");
        } else if (marks >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }
    }
}

class School {

    private Student[] students = {
        new Student(1, "Ajith", 95),
        new Student(2, "Rahul", 80),
        new Student(3, "Arun", 65),
        new Student(4, "Kiran", 40)
    };

    public void displayStudents() {

        for (Student s : students) {
            System.out.println("\n------------------");
            s.displayDetails();
            s.calculateGrade();
        }
    }

    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println("\nStudent Found!");
                s.displayDetails();
                s.calculateGrade();
                return;
            }
        }

        System.out.println("Student not found!");
    }
}

public class StudentMain {

    public static void main(String[] args) {

        School school = new School();

        System.out.println("Student Management System - Version B");
        System.out.println("Student Management System - Version A");
        // Display all students
        school.displayStudents();

        // Search student
        school.searchStudent(2);

        // Search unavailable student
        school.searchStudent(10);

        System.out.println("Student project updated!");
    }
}