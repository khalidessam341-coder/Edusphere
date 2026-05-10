package com.mycompany.education;

public class Assignment {
    private int assignment_id;
    private String title;
    private int course_id;

    public Assignment(int assignment_id, String title, int course_id) {
        this.assignment_id = assignment_id;
        this.title = title;
        this.course_id = course_id;
    }

    public int getAssignment_id() {
        return assignment_id; 
    }
    public void setAssignment_id(int assignment_id) { 
        this.assignment_id = assignment_id; 
    }

    public String getTitle() {
        return title; 
    }
    public void setTitle(String title) {
        this.title = title; 
    }

    public int getCourse_id() {
        return course_id; 
    }
    public void setCourse_id(int course_id) { 
        this.course_id = course_id;
    }
}