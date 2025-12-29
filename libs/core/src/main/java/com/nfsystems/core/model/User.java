package com.nfsystems.core.model;

public class User {
    private String id;
    private String username;
    private String password;
    private String role;
    private boolean passwordReset;

    //Default constructor for Jackson
    public User()
    {

    }
    /*
        username is main login method, id is alternate
     */

    public User(String id, String username, String password, String role, boolean passwordReset) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.passwordReset = passwordReset;

    }

    public String getId() {return id;}

    public void setId(String id) {this.id = id;}

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {return role;}


    public void setRole(String role) {this.role = role;}

    public boolean passwordResetRequired() {return passwordReset;}

    public void setPasswordReset(boolean passwordReset) {this.passwordReset = passwordReset;}
}
