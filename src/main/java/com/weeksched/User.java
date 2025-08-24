/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

/**
 *
 * @author User
 */
public class User {
    
    private int user_no;
    private String name;
    private String role;
    private String email;
    private String section;
    
    public User(int user_no, String name, String role, String email, String section) {
        this.user_no = user_no;
        this.name = name;
        this.role = role;
        this.email = email;
        this.section = section;
    }
    
    public int getUserId(){ return user_no; }
    public String getName(){ return name; } 
    public String getRole(){ return role; } 
    public String getEmail(){ return email; } 
    public String getSection(){ return section; }     
}
