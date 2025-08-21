/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.weeksched;

import java.sql.*;

public class Student {
    public static void viewSchedule(int studentId) {
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM schedules WHERE student_id=?";
            
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, studentId);
            ResultSet rs = stmt.executeQuery();

            System.out.println("📅 Your Schedule:");
            while (rs.next()) {
                System.out.println(
                    rs.getString("course") + " | " +
                    rs.getTimestamp("date_time") + " | " +
                    rs.getString("status")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
