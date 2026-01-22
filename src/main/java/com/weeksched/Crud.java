/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author User
 */
public  class Crud {
    
    private Connection conn = DBConnection.getConnection();
    
    public void addSchedule(String name, String day, String start_time, String end_time, int instructor_id, String section, String status, String room){
         try{
            String sql = "INSERT INTO schedule (name, day, start_time, end_time,  instructor_id, section, status, room ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, name);
            stmt.setString(2, day);
            stmt.setString(3, start_time);
            stmt.setString(4, end_time);
            stmt.setInt(5, instructor_id);
            stmt.setString(6, section);
            stmt.setString(7, status);
            stmt.setString(8, room);
        }
         
        catch (SQLException e){
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
    
}
