/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import java.sql.*;

public class Instructor {
    
    public static void updateScheduleStatus(int scheduleId, String newStatus) {
        try {
            Connection conn = DBConnection.getConnection();
            
            // Update
            String sql = "UPDATE schedules SET status=? WHERE id=?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, newStatus);
            stmt.setInt(2, scheduleId);
            stmt.executeUpdate();

            // Fetch student email for notification
            sql = "SELECT u.email FROM schedules s JOIN users u ON s.student_id=u.id WHERE s.id=?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, scheduleId);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                String studentEmail = rs.getString("email");
                EmailService.sendEmail(studentEmail, "Class Update", "Your class has been " + newStatus);
            }
            System.out.println("✅ Schedule updated & student notified!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
