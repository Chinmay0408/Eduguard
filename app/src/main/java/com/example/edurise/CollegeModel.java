package com.example.edurise.models;

public class CollegeModel {
    public String name, city, adminEmail;
    public int totalStudents;

    public CollegeModel() {}

    public CollegeModel(String name, String city, String adminEmail, int totalStudents) {
        this.name = name;
        this.city = city;
        this.adminEmail = adminEmail;
        this.totalStudents = totalStudents;
    }
}
