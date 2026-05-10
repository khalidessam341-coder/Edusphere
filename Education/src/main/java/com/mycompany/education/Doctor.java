package com.mycompany.education;

public class Doctor extends User {
    public Doctor(String user_ID, String username, String password, String name) {
        super(user_ID, username, password, name, "doctor");
    }
}