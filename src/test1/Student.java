package test1;

import java.util.Scanner;
import java.util.ArrayList;

public class Student {
    String name;
    int tamil, english, math, science, social;
    int total, average;

    // Constructor
    Student(String name, int tamil, int english, int math, int science, int social) {
        this.name = name;
        this.tamil = tamil;
        this.english = english;
        this.math = math;
        this.science = science;
        this.social = social;
    }

    // Methods
    void cal() {
        total = tamil + english + math + science + social;
    }

    void Mark() {
        average = total / 5;
    }

    void display() {
        System.out.println("\n---- Student Report ----");
        System.out.println("Name: " + name);
        System.out.println("Tamil: " + tamil);
        System.out.println("English: " + english);
        System.out.println("Math: " + math);
        System.out.println("Science: " + science);
        System.out.println("Social: " + social);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.print("Enter number of Students: ");
        int n = sc.nextInt();
        sc.nextLine();  // Consume newline

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Enter details for Student " + i + " ---");

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter tamil mark: ");
            int tamil = sc.nextInt();

            System.out.print("Enter english mark: ");
            int english = sc.nextInt();

            System.out.print("Enter math mark: ");
            int math = sc.nextInt();

            System.out.print("Enter science mark: ");
            int science = sc.nextInt();

            System.out.print("Enter social mark: ");
            int social = sc.nextInt();
            sc.nextLine();  // Consume newline

            Student student = new Student(name, tamil, english, math, science, social);
            student.cal();
            student.Mark();

            String result = (student.average >= 40) ? "Pass" : "Fail";
            System.out.println("Result: " + result);

            int cgpa = student.average / 10;
            System.out.println("CGPA: " + cgpa);

            switch (cgpa) {
                case 10:
                    System.out.println("Topper");
                    break;
                case 9:
                    System.out.println("Grade A");
                    break;
                case 8:
                    System.out.println("Grade B");
                    break;
                case 7:
                    System.out.println("Grade C");
                    break;
                case 6:
                    System.out.println("Grade D");
                    break;
                default:
                    System.out.println("Worst Student");
                    break;
            }

            students.add(student);
        }

        System.out.println("\n==== Final Student Report ====");
        for (Student s : students) {
            s.display();
        }

        System.out.println("\nPress Enter to exit...");
        sc.nextLine();
        
    }
    
}
