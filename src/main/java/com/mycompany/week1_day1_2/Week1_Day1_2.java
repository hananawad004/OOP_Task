/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */
package com.mycompany.week1_day1_2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author Eng.Hanan Awad
 */
public class Week1_Day1_2 {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Course> courses = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.println("1.Add stuent");
        System.out.println("2.Add course");
        System.out.println("3. Enroll Student in Course");
        System.out.println("4. Show Students and their courses");
        System.out.println("5.Exit");

        while (true) {
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {

                case 1:
                    System.out.println("enter student name");
                    String studentname = scanner.nextLine();
                    System.out.println("enter student id");
                    int studentid = scanner.nextInt();
                    scanner.nextLine();
                    Student student1 = new Student(studentname, studentid);
                    students.add(student1);
                    System.out.println("student added");
                    break;
                case 2:
                    System.out.print("Enter course title: ");
                    String courseTitle = scanner.nextLine();
                    System.out.print("Enter course code: ");
                    String courseCode = scanner.nextLine();
                    courses.add(new Course(courseTitle, courseCode));
                    System.out.println("Course added!");
                    break;

                case 3:
                    if (students.isEmpty() || courses.isEmpty()) {
                        System.out.println("No students or courses available to enroll.");
                        break;
                    }

                    System.out.println("Students ");
                    for (int i = 0; i < students.size(); i++) {
                        System.out.println((i + 1) + ". " + students.get(i));
                    }
                    System.out.print("Select student number: ");
                    int sIndex = scanner.nextInt() - 1;
                    scanner.nextLine();

                    System.out.println(" Courses ");
                    for (int i = 0; i < courses.size(); i++) {
                        System.out.println((i + 1) + ". " + courses.get(i));
                    }
                    System.out.print("Select course number: ");
                    int cIndex = scanner.nextInt() - 1;
                    scanner.nextLine();

                    if (sIndex >= 0 && sIndex < students.size() && cIndex >= 0 && cIndex < courses.size()) {
                        students.get(sIndex).enroll(courses.get(cIndex));
                        System.out.println("Student enrolled in course!");
                    } else {
                        System.out.println("Invalid selection.");
                    }
                    break;

                case 4:
                    System.out.println(" Students and their courses ");
                    for (Student s : students) {
                        System.out.print(s + " enrolled in: ");
                        if (s.getCourse().isEmpty()) {
                            System.out.println("No courses");
                        } else {
                            for (Course c : s.getCourse()) {
                                System.out.print(c.getTitle() + " ");
                            }
                            System.out.println();
                        }
                    }
                    break;
                case 5:
                    System.out.println("Exiting");

                default:
                    System.out.println("Invalid option. Try again.");
            }

        }
    }
}
