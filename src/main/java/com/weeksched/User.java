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
    
    private String user_id;
    private String name;
    private String role;
    
    public User(String user_id, String name, String role) {
        this.user_id = user_id;
        this.name = name;
        this.role = role;
    }
    
    public String getId(){ return user_id; }
    public String getName(){ return name; } 
    public String getRole(){ return role; } 

}
