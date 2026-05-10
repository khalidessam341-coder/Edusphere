package com.mycompany.education;

public class Student extends User {
    public Student(String user_ID, String username, String password, String name) {
        super(user_ID, username, password, name, "student");
    }
}