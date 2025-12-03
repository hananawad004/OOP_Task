/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.week1_day1_2;

import java.util.ArrayList;

/**
 *
 * @author Eng.Hanan Awad
 */
public class Course {

    private String title;
    private String code;
    private ArrayList<Student> students;

    public Course() {
    }

    public Course(String title, String code) {
        this.title = title;
        this.code = code;
        this.students = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public ArrayList<Student> getStudents() {
        return students;
    }

    public void setStudents(ArrayList<Student> students) {
        this.students = students;
    }

    public void addstudent(Student student) {
        if (!students.contains(student)) {
            students.add(student);
        }
    }

    @Override
    public String toString() {
        return "Course{" + "title=" + title + ", code=" + code + '}';
    }

}
