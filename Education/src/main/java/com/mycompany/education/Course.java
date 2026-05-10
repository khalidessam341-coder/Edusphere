package com.mycompany.education;

public class Course {
    private int course_id;
    private String course_name;
    private String doctor_id;

    public Course(int course_id, String course_name, String doctor_id) {
        this.course_id = course_id;
        this.course_name = course_name;
        this.doctor_id = doctor_id;
    }

    public int getCourse_id() {
        return course_id; 
    }
    
    public void setCourse_id(int course_id) {
        this.course_id = course_id; 
    }

    public String getCourse_name() {
        return course_name; 
    }
    public void setCourse_name(String course_name) {
        this.course_name = course_name; 
    }

    public String getDoctor_id() {
        return doctor_id; 
    }
    
    public void setDoctor_id(String doctor_id) {
        this.doctor_id = doctor_id; 
    }
}