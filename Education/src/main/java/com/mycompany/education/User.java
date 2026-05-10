package com.mycompany.education;

public abstract class User {
    protected String user_ID;
    protected String username;
    protected String password;
    protected String name;
    protected String role;

    public User(String user_ID, String username, String password, String name, String role) {
        this.user_ID = user_ID;
        this.username = username;
        this.password = password;
        this.name = name;
        this.role = role;
    }

    public String getUser_ID() { return user_ID; }
    public void setUser_ID(String user_ID) { this.user_ID = user_ID; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}