/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hr.algebra.model;

/**
 *
 * @author Luka
 */
public class User {

    private String UserName;
    private String Password;
    private int Admin;

    public User(String UserName, String Password, int isAdmin) {
        this.UserName = UserName;
        this.Password = Password;
        this.Admin = isAdmin;
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String UserName) {
        this.UserName = UserName;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public int getAdmin() {
        return Admin;
    }
    public void setAdmin(int isAdmin) {
        this.Admin = isAdmin;
    }

    

    
    public User() {
    }
    
    
    
}
