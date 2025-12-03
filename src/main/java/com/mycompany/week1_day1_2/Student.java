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
public class Student {

    private String name;
    private int id;
    private ArrayList<Course> courses;

    public Student() {
    }

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public ArrayList<Course> getCourse() {
        return courses;
    }

    public void setCourse(ArrayList<Course> course) {
        this.courses = course;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void enroll(Course course) {
       if(!courses.contains(course)){
           courses.add(course);
           course.addstudent(this);
       }
    }

    @Override
    public String toString() {
        return "Student{" + "name=" + name + ", id=" + id  + '}';
    }

}
